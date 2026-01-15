package hoang.huu.nghia;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main class của Spring Boot application
 * @SpringBootApplication: Kết hợp 3 annotations:
 *   - @Configuration: Đánh dấu đây là configuration class
 *   - @EnableAutoConfiguration: Tự động cấu hình Spring Boot
 *   - @ComponentScan: Tự động scan các components trong package và sub-packages
 */
@SpringBootApplication
public class ProductInventoryApplication {
    
    /**
     * Main method - entry point của application
     * SpringApplication.run: Khởi động Spring Boot application
     * 
     * @param args: Command line arguments
     */
    public static void main(String[] args) {
        // Khởi động Spring Boot application
        // Tự động scan và load tất cả beans, configurations, controllers, services, etc.
        SpringApplication.run(ProductInventoryApplication.class, args);
    }
}
