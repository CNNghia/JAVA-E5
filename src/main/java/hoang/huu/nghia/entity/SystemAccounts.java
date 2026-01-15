package hoang.huu.nghia.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entity class đại diện cho bảng SystemAccounts trong database
 * Sử dụng JPA annotations để map với database table
 */
@Entity
@Table(name = "SystemAccounts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SystemAccounts {
    
    /**
     * @Id: Đánh dấu đây là primary key
     * @GeneratedValue: Tự động generate giá trị ID (strategy = IDENTITY sử dụng AUTO_INCREMENT của MySQL)
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "AccountID")
    private Integer accountID; // ID của tài khoản
    
    /**
     * @Column: Map với cột trong database
     * Role: 1=admin, 2=manager, 3=analyst, others=no access
     */
    @Column(name = "Role", nullable = false)
    private Integer role; // Vai trò của người dùng
    
    /**
     * IsActive: Trạng thái hoạt động của tài khoản (true/false)
     */
    @Column(name = "IsActive", nullable = false)
    private Boolean isActive; // Tài khoản có đang hoạt động không
    
    /**
     * Username: Tên đăng nhập
     */
    @Column(name = "Username", length = 100, nullable = false, unique = true)
    private String username; // Tên người dùng
    
    /**
     * Email: Địa chỉ email (dùng để đăng nhập)
     */
    @Column(name = "Email", length = 255, nullable = false, unique = true)
    private String email; // Email đăng nhập
    
    /**
     * Password: Mật khẩu (nên được hash trước khi lưu)
     */
    @Column(name = "Password", length = 255, nullable = false)
    private String password; // Mật khẩu (đã được hash)
}
