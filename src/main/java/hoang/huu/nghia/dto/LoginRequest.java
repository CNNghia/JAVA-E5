package hoang.huu.nghia.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO (Data Transfer Object) cho request đăng nhập
 * Chứa thông tin email và password từ client
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequest {
    
    /**
     * @NotBlank: Validation - email không được để trống
     * @Email: Validation - phải đúng format email
     */
    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email; // Email đăng nhập
    
    /**
     * @NotBlank: Validation - password không được để trống
     */
    @NotBlank(message = "Password is required")
    private String password; // Mật khẩu
}
