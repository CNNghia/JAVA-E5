package hoang.huu.nghia.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DTO cho response Product
 * Bao gồm thông tin product và category để trả về cho client
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponseDTO {
    private Integer productID;
    private Integer categoryID;
    private String categoryName; // Tên category để hiển thị
    private Integer quantity;
    private LocalDate releaseDate;
    private String productName;
    private String material;
    private BigDecimal price;
}
