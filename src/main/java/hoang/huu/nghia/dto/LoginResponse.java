package hoang.huu.nghia.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO cho response đăng nhập
 * Trả về JWT token và role của user sau khi đăng nhập thành công
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {
    private String token; // JWT token để xác thực các request tiếp theo
    private String role; // Role của user: "admin", "manager", "analyst", hoặc null
}
