package hoang.huu.nghia.repository;

import hoang.huu.nghia.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface cho Product entity
 * Cung cấp các method CRUD và custom queries cho Product
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
    
    /**
     * Tìm tất cả products và load category info (EAGER fetch)
     * Spring Data JPA tự động tạo query
     */
    @Query("SELECT p FROM Product p JOIN FETCH p.category")
    List<Product> findAllWithCategory();
    
    /**
     * Tìm product theo ID và load category info
     * @Param: Bind parameter vào query
     */
    @Query("SELECT p FROM Product p JOIN FETCH p.category WHERE p.productID = :id")
    Optional<Product> findByIdWithCategory(@Param("id") Integer id);
    
    /**
     * Tìm products theo tên (case-insensitive, partial match)
     * %:pattern%: Tìm kiếm không phân biệt hoa thường, khớp một phần
     */
    @Query("SELECT p FROM Product p JOIN FETCH p.category WHERE LOWER(p.productName) LIKE LOWER(CONCAT('%', :pattern, '%'))")
    List<Product> searchByProductName(@Param("pattern") String pattern);
}
