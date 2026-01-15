package hoang.huu.nghia.service;

import hoang.huu.nghia.dto.LoginRequest;
import hoang.huu.nghia.dto.LoginResponse;
import hoang.huu.nghia.entity.SystemAccounts;
import hoang.huu.nghia.repository.SystemAccountsRepository;
import hoang.huu.nghia.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * Service xử lý logic authentication
 * Xử lý đăng nhập và tạo JWT token
 */
@Service
public class AuthService {
    
    @Autowired
    private SystemAccountsRepository systemAccountsRepository; // Repository để truy vấn database
    
    @Autowired
    private PasswordEncoder passwordEncoder; // Encoder để hash/verify password
    
    @Autowired
    private JwtUtil jwtUtil; // Utility để tạo JWT token
    
    /**
     * Map role từ Integer sang String
     * 1 = admin, 2 = manager, 3 = analyst, others = null (no access)
     */
    private static final Map<Integer, String> ROLE_MAP = new HashMap<>();
    static {
        ROLE_MAP.put(1, "admin");
        ROLE_MAP.put(2, "manager");
        ROLE_MAP.put(3, "analyst");
    }
    
    /**
     * Xử lý đăng nhập
     * @param loginRequest: Thông tin email và password
     * @return LoginResponse chứa token và role nếu đăng nhập thành công
     * @throws RuntimeException nếu email/password sai hoặc tài khoản không active
     */
    public LoginResponse login(LoginRequest loginRequest) {
        // Tìm tài khoản theo email và trạng thái active
        SystemAccounts account = systemAccountsRepository
                .findByEmailAndIsActiveTrue(loginRequest.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password")); // Nếu không tìm thấy thì throw exception
        
        // Kiểm tra password
        // passwordEncoder.matches: So sánh password plain text với password đã hash trong database
        if (!passwordEncoder.matches(loginRequest.getPassword(), account.getPassword())) {
            throw new RuntimeException("Invalid email or password"); // Password sai
        }
        
        // Lấy role từ account
        String role = ROLE_MAP.get(account.getRole());
        
        // Nếu role không phải admin, manager, analyst thì không cấp token
        if (role == null) {
            throw new RuntimeException("Access denied: Role not authorized"); // Role không được phép
        }
        
        // Tạo JWT token với email và role
        String token = jwtUtil.generateToken(account.getEmail(), role);
        
        // Trả về response với token và role
        return new LoginResponse(token, role);
    }
}
