package hoang.huu.nghia.controller;

import hoang.huu.nghia.dto.ProductDTO;
import hoang.huu.nghia.dto.ProductResponseDTO;
import hoang.huu.nghia.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller xử lý các request liên quan đến Product
 * @PreAuthorize: Kiểm tra quyền truy cập dựa trên role trong JWT token
 */
@RestController
@RequestMapping("/api/products")
public class ProductController {
    
    @Autowired
    private ProductService productService; // Service xử lý logic Product
    
    /**
     * GET /api/products
     * Lấy tất cả products với category info
     * @PreAuthorize: Chỉ cho phép các role đã authenticated (hasAnyRole)
     * hasAnyRole('admin', 'manager', 'analyst'): Cho phép admin, manager, analyst
     * 
     * @return ResponseEntity chứa danh sách products
     */
    @GetMapping
    @PreAuthorize("hasAnyRole('admin', 'manager', 'analyst')")
    public ResponseEntity<List<ProductResponseDTO>> getAllProducts() {
        List<ProductResponseDTO> products = productService.getAllProducts();
        return ResponseEntity.ok(products); // Status 200 OK
    }
    
    /**
     * GET /api/products/{id}
     * Lấy product theo ID
     * @PathVariable: Lấy giá trị từ URL path
     * 
     * @param id: Product ID từ URL
     * @return ResponseEntity chứa product hoặc 404 Not Found
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('admin', 'manager', 'analyst')")
    public ResponseEntity<?> getProductById(@PathVariable Integer id) {
        try {
            ProductResponseDTO product = productService.getProductById(id);
            return ResponseEntity.ok(product); // Status 200 OK
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Product not found"); // Status 404 Not Found
        }
    }
    
    /**
     * POST /api/products
     * Tạo product mới
     * @PreAuthorize: Chỉ cho phép admin và manager (hasAnyRole)
     * @Valid: Kích hoạt validation cho ProductDTO (@Pattern, @Min, @DecimalMin)
     * 
     * @param productDTO: Thông tin product từ request body
     * @return ResponseEntity chứa product vừa tạo hoặc error message
     */
    @PostMapping
    @PreAuthorize("hasAnyRole('admin', 'manager')")
    public ResponseEntity<?> createProduct(@Valid @RequestBody ProductDTO productDTO) {
        try {
            ProductResponseDTO createdProduct = productService.createProduct(productDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdProduct); // Status 201 Created
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error creating product: " + e.getMessage()); // Status 400 Bad Request
        }
    }
    
    /**
     * PUT /api/products/{id}
     * Cập nhật product
     * @PreAuthorize: Chỉ cho phép admin và manager
     * 
     * @param id: Product ID từ URL
     * @param productDTO: Thông tin product mới từ request body
     * @return ResponseEntity chứa product đã cập nhật hoặc error message
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('admin', 'manager')")
    public ResponseEntity<?> updateProduct(@PathVariable Integer id, 
                                           @Valid @RequestBody ProductDTO productDTO) {
        try {
            productDTO.setProductID(id); // Set ID từ URL vào DTO
            ProductResponseDTO updatedProduct = productService.updateProduct(id, productDTO);
            return ResponseEntity.ok(updatedProduct); // Status 200 OK
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error updating product: " + e.getMessage()); // Status 400 Bad Request
        }
    }
    
    /**
     * DELETE /api/products/{id}
     * Xóa product
     * @PreAuthorize: Chỉ cho phép admin và manager
     * 
     * @param id: Product ID từ URL
     * @return ResponseEntity với status 204 No Content hoặc error message
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('admin', 'manager')")
    public ResponseEntity<?> deleteProduct(@PathVariable Integer id) {
        try {
            productService.deleteProduct(id);
            return ResponseEntity.noContent().build(); // Status 204 No Content
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Product not found"); // Status 404 Not Found
        }
    }
    
    /**
     * GET /api/products/search?q={query}
     * Tìm kiếm products theo tên
     * @RequestParam: Lấy giá trị từ query parameter
     * 
     * @param query: Từ khóa tìm kiếm
     * @return ResponseEntity chứa danh sách products tìm được
     */
    @GetMapping("/search")
    @PreAuthorize("hasAnyRole('admin', 'manager', 'analyst')")
    public ResponseEntity<List<ProductResponseDTO>> searchProducts(@RequestParam String q) {
        List<ProductResponseDTO> products = productService.searchProducts(q);
        return ResponseEntity.ok(products); // Status 200 OK
    }
}
