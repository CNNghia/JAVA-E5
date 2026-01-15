package hoang.huu.nghia.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DTO cho Product entity
 * Dùng để nhận dữ liệu từ client và validate trước khi lưu vào database
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {
    
    private Integer productID; // ID của product (null khi tạo mới)
    
    /**
     * @NotNull: CategoryID không được null
     */
    @NotNull(message = "CategoryID is required")
    private Integer categoryID; // ID của category
    
    /**
     * @Min: Giá trị tối thiểu là 0
     */
    @Min(value = 0, message = "Quantity must be >= 0")
    private Integer quantity; // Số lượng
    
    private LocalDate releaseDate; // Ngày phát hành
    
    /**
     * @NotBlank: ProductName không được để trống
     * @Pattern: Validation theo regex - phải bắt đầu bằng chữ hoa, sau đó 2-50 ký tự chữ/số/khoảng trắng
     * ^[A-Z]: Bắt đầu bằng chữ hoa
     * [a-zA-Z0-9\s]{2,50}: 2-50 ký tự chữ, số hoặc khoảng trắng
     */
    @NotBlank(message = "ProductName is required")
    @Pattern(regexp = "^[A-Z][a-zA-Z0-9\\s]{2,50}$", 
             message = "ProductName must start with uppercase letter and be 3-51 characters")
    private String productName; // Tên sản phẩm
    
    private String material; // Chất liệu
    
    /**
     * @NotNull: Price không được null
     * @DecimalMin: Giá trị tối thiểu là 0.01 (phải > 0)
     */
    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.01", message = "Price must be > 0")
    private BigDecimal price; // Giá sản phẩm
}
