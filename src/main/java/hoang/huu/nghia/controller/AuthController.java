package hoang.huu.nghia.controller;

import hoang.huu.nghia.dto.LoginRequest;
import hoang.huu.nghia.dto.LoginResponse;
import hoang.huu.nghia.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller xử lý các request liên quan đến authentication
 * @RestController: Đánh dấu đây là REST controller, tự động convert response sang JSON
 * @RequestMapping: Base path cho tất cả endpoints trong controller này
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    
    @Autowired
    private AuthService authService; // Service xử lý logic authentication
    
    /**
     * Endpoint đăng nhập
     * @PostMapping: Chỉ nhận POST requests
     * @Valid: Kích hoạt validation cho LoginRequest (@NotBlank, @Email)
     * @RequestBody: Parse JSON request body thành LoginRequest object
     * 
     * @param loginRequest: Thông tin email và password từ client
     * @return ResponseEntity chứa LoginResponse (token và role) hoặc error message
     */
    @PostMapping
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest loginRequest) {
        try {
            // Gọi service để xử lý đăng nhập
            LoginResponse response = authService.login(loginRequest);
            // Trả về response với status 200 OK
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            // Nếu có lỗi (sai email/password, role không được phép), trả về 401 Unauthorized
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Authentication failed: " + e.getMessage());
        }
    }
}
