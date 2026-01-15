package hoang.huu.nghia.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Entity class đại diện cho bảng Category trong database
 * Có quan hệ One-to-Many với Product (một category có nhiều products)
 */
@Entity
@Table(name = "Category")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Category {
    
    /**
     * Primary key của Category
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CategoryID")
    private Integer categoryID; // ID của category
    
    /**
     * Tên của category
     */
    @Column(name = "CategoryName", length = 255, nullable = false)
    private String categoryName; // Tên category
    
    /**
     * Mô tả về category
     */
    @Column(name = "Description", length = 500)
    private String description; // Mô tả category
    
    /**
     * @OneToMany: Quan hệ một-nhiều với Product
     * mappedBy: Tên field trong Product entity trỏ về Category
     * cascade: Khi xóa category, các products liên quan cũng bị xóa (tùy chọn)
     * fetch: Lazy loading - chỉ load products khi cần thiết
     */
    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Product> products; // Danh sách products thuộc category này
}
