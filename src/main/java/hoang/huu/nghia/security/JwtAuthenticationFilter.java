package hoang.huu.nghia.security;

import hoang.huu.nghia.util.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.lang.NonNull;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

/**
 * Filter để xác thực JWT token trong mỗi request
 * OncePerRequestFilter: Đảm bảo filter chỉ chạy một lần cho mỗi request
 */
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    
    @Autowired
    private JwtUtil jwtUtil; // Utility để xử lý JWT token
    
    /**
     * Phương thức chính của filter
     * Được gọi trước khi request đến controller
     * 
     * @param request: HTTP request
     * @param response: HTTP response
     * @param filterChain: Chain của các filters
     */
    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request,
                                   @NonNull HttpServletResponse response,
                                   @NonNull FilterChain filterChain)
            throws ServletException, IOException {
        
        // Lấy token từ header "Authorization"
        // Format: "Bearer <token>"
        String authHeader = request.getHeader("Authorization");
        
        // Kiểm tra xem có token không
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            // Lấy token (bỏ phần "Bearer ")
            String token = authHeader.substring(7);
            
            try {
                // Validate token
                if (jwtUtil.validateToken(token)) {
                    // Lấy email và role từ token
                    String email = jwtUtil.getEmailFromToken(token);
                    String role = jwtUtil.getRoleFromToken(token);
                    
                    // Tạo authentication object với role
                    // SimpleGrantedAuthority: Đại diện cho một quyền (role)
                    SimpleGrantedAuthority authority = new SimpleGrantedAuthority("ROLE_" + role);
                    UsernamePasswordAuthenticationToken authentication = 
                            new UsernamePasswordAuthenticationToken(
                                    email, // Principal (người dùng)
                                    null, // Credentials (không cần vì đã xác thực)
                                    Collections.singletonList(authority) // Authorities (roles)
                            );
                    
                    // Set thông tin request vào authentication
                    authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    
                    // Set authentication vào SecurityContext
                    // Spring Security sẽ sử dụng thông tin này để kiểm tra quyền truy cập
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }
            } catch (Exception e) {
                // Nếu token không hợp lệ, không set authentication
                // Request sẽ bị từ chối ở SecurityConfig
                logger.error("JWT token validation failed", e);
            }
        }
        
        // Tiếp tục filter chain
        filterChain.doFilter(request, response);
    }
}
