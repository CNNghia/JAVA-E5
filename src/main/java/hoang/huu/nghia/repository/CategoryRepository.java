package hoang.huu.nghia.repository;

import hoang.huu.nghia.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface cho Category entity
 * Cung cấp các method CRUD cơ bản cho Category
 */
@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {
    // Có thể thêm các custom query methods ở đây nếu cần
}
