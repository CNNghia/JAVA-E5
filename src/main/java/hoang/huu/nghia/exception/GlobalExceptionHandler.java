package hoang.huu.nghia.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

/**
 * Global Exception Handler
 * Xử lý tất cả exceptions trong ứng dụng và trả về response phù hợp
 * @RestControllerAdvice: Áp dụng cho tất cả controllers
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
    
    /**
     * Xử lý validation errors (@Valid)
     * Khi request body không pass validation, Spring sẽ throw MethodArgumentNotValidException
     * 
     * @param ex: Exception chứa thông tin validation errors
     * @return ResponseEntity với status 400 và danh sách lỗi validation
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(
            MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        
        // Lấy tất cả validation errors
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField(); // Tên field bị lỗi
            String errorMessage = error.getDefaultMessage(); // Thông báo lỗi
            errors.put(fieldName, errorMessage); // Thêm vào map
        });
        
        // Trả về status 400 Bad Request với danh sách lỗi
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }
    
    /**
     * Xử lý RuntimeException (business logic errors)
     * 
     * @param ex: RuntimeException
     * @return ResponseEntity với status 400 và thông báo lỗi
     */
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleRuntimeException(RuntimeException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body("Error: " + ex.getMessage());
    }
    
    /**
     * Xử lý tất cả exceptions khác
     * 
     * @param ex: Exception
     * @return ResponseEntity với status 500 và thông báo lỗi
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGenericException(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Internal server error: " + ex.getMessage());
    }
}
