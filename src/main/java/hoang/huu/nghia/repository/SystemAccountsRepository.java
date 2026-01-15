package hoang.huu.nghia.repository;

import hoang.huu.nghia.entity.SystemAccounts;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository interface cho SystemAccounts entity
 * JpaRepository cung cấp các method CRUD cơ bản: save, findById, findAll, delete, etc.
 */
@Repository
public interface SystemAccountsRepository extends JpaRepository<SystemAccounts, Integer> {
    
    /**
     * Tìm tài khoản theo email
     * Spring Data JPA tự động tạo query từ tên method
     * Tương đương với: SELECT * FROM SystemAccounts WHERE Email = ?
     */
    Optional<SystemAccounts> findByEmail(String email);
    
    /**
     * Kiểm tra xem email đã tồn tại chưa
     * Tương đương với: SELECT COUNT(*) > 0 FROM SystemAccounts WHERE Email = ?
     */
    boolean existsByEmail(String email);
    
    /**
     * Tìm tài khoản theo email và trạng thái active
     * Tương đương với: SELECT * FROM SystemAccounts WHERE Email = ? AND IsActive = ?
     */
    Optional<SystemAccounts> findByEmailAndIsActiveTrue(String email);
}
