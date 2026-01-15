package hoang.huu.nghia.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Entity class đại diện cho bảng Product trong database
 * Có quan hệ Many-to-One với Category (nhiều products thuộc một category)
 */
@Entity
@Table(name = "Product")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    
    /**
     * Primary key của Product
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ProductID")
    private Integer productID; // ID của product
    
    /**
     * @ManyToOne: Quan hệ nhiều-một với Category
     * @JoinColumn: Tên cột foreign key trong bảng Product
     * fetch: EAGER - load category ngay khi load product
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "CategoryID", nullable = false)
    private Category category; // Category mà product này thuộc về
    
    /**
     * Số lượng sản phẩm trong kho
     */
    @Column(name = "Quantity", nullable = false)
    private Integer quantity; // Số lượng sản phẩm
    
    /**
     * Ngày phát hành sản phẩm
     */
    @Column(name = "ReleaseDate")
    private LocalDate releaseDate; // Ngày phát hành
    
    /**
     * Tên sản phẩm (phải validate theo regex: ^[A-Z][a-zA-Z0-9\s]{2,50}$)
     */
    @Column(name = "ProductName", length = 255, nullable = false)
    private String productName; // Tên sản phẩm
    
    /**
     * Chất liệu của sản phẩm
     */
    @Column(name = "Material", length = 100)
    private String material; // Chất liệu
    
    /**
     * Giá sản phẩm (DECIMAL(10,2) trong database)
     */
    @Column(name = "Price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price; // Giá sản phẩm
}
