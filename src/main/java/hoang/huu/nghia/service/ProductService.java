package hoang.huu.nghia.service;

import hoang.huu.nghia.dto.ProductDTO;
import hoang.huu.nghia.dto.ProductResponseDTO;
import hoang.huu.nghia.entity.Category;
import hoang.huu.nghia.entity.Product;
import hoang.huu.nghia.repository.CategoryRepository;
import hoang.huu.nghia.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Service xử lý logic business cho Product
 * Chuyển đổi giữa Entity và DTO, xử lý các operations CRUD
 */
@Service
@Transactional
public class ProductService {
    
    @Autowired
    private ProductRepository productRepository; // Repository để truy vấn Product
    
    @Autowired
    private CategoryRepository categoryRepository; // Repository để truy vấn Category
    
    /**
     * Lấy tất cả products với category info
     * @return List<ProductResponseDTO>
     */
    public List<ProductResponseDTO> getAllProducts() {
        // Lấy tất cả products và load category (JOIN FETCH)
        List<Product> products = productRepository.findAllWithCategory();
        // Convert từ Entity sang DTO
        return products.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Lấy product theo ID
     * @param id: Product ID
     * @return ProductResponseDTO
     * @throws RuntimeException nếu không tìm thấy
     */
    public ProductResponseDTO getProductById(Integer id) {
        Integer productId = Objects.requireNonNull(id, "Product ID is required");
        Product product = productRepository.findByIdWithCategory(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        return convertToDTO(product);
    }
    
    /**
     * Tạo product mới
     * @param productDTO: Thông tin product từ client
     * @return ProductResponseDTO của product vừa tạo
     * @throws RuntimeException nếu category không tồn tại
     */
    public ProductResponseDTO createProduct(ProductDTO productDTO) {
        // Tìm category theo ID
        Integer categoryId = Objects.requireNonNull(productDTO.getCategoryID(), "CategoryID is required");
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        
        // Convert DTO sang Entity
        Product product = convertToEntity(productDTO);
        product.setCategory(category); // Set category
        
        // Lưu vào database
        Product savedProduct = productRepository.save(product);
        
        // Reload với category để đảm bảo có đầy đủ thông tin
        Integer savedId = Objects.requireNonNull(savedProduct.getProductID(), "Saved product ID is null");
        return convertToDTO(productRepository.findByIdWithCategory(savedId)
                .orElse(savedProduct));
    }
    
    /**
     * Cập nhật product
     * @param id: Product ID
     * @param productDTO: Thông tin product mới
     * @return ProductResponseDTO của product đã cập nhật
     * @throws RuntimeException nếu product hoặc category không tồn tại
     */
    public ProductResponseDTO updateProduct(Integer id, ProductDTO productDTO) {
        Integer productId = Objects.requireNonNull(id, "Product ID is required");
        // Tìm product hiện tại
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        
        // Tìm category mới nếu có thay đổi
        Integer categoryId = Objects.requireNonNull(productDTO.getCategoryID(), "CategoryID is required");
        if (!product.getCategory().getCategoryID().equals(categoryId)) {
            Category category = categoryRepository.findById(categoryId)
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            product.setCategory(category);
        }
        
        // Cập nhật thông tin product
        product.setProductName(productDTO.getProductName());
        product.setPrice(productDTO.getPrice());
        product.setQuantity(productDTO.getQuantity());
        product.setMaterial(productDTO.getMaterial());
        product.setReleaseDate(productDTO.getReleaseDate());
        
        // Lưu vào database
        Product updatedProduct = productRepository.save(product);
        
        // Reload với category
        Integer updatedId = Objects.requireNonNull(updatedProduct.getProductID(), "Updated product ID is null");
        return convertToDTO(productRepository.findByIdWithCategory(updatedId)
                .orElse(updatedProduct));
    }
    
    /**
     * Xóa product
     * @param id: Product ID
     * @throws RuntimeException nếu product không tồn tại
     */
    public void deleteProduct(Integer id) {
        Integer productId = Objects.requireNonNull(id, "Product ID is required");
        if (!productRepository.existsById(productId)) {
            throw new RuntimeException("Product not found");
        }
        productRepository.deleteById(productId);
    }
    
    /**
     * Tìm kiếm products theo tên
     * @param pattern: Từ khóa tìm kiếm
     * @return List<ProductResponseDTO>
     */
    public List<ProductResponseDTO> searchProducts(String pattern) {
        List<Product> products = productRepository.searchByProductName(pattern);
        return products.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Convert Product Entity sang ProductResponseDTO
     * @param product: Product entity
     * @return ProductResponseDTO
     */
    private ProductResponseDTO convertToDTO(Product product) {
        ProductResponseDTO dto = new ProductResponseDTO();
        dto.setProductID(product.getProductID());
        dto.setCategoryID(product.getCategory().getCategoryID());
        dto.setCategoryName(product.getCategory().getCategoryName());
        dto.setProductName(product.getProductName());
        dto.setPrice(product.getPrice());
        dto.setQuantity(product.getQuantity());
        dto.setMaterial(product.getMaterial());
        dto.setReleaseDate(product.getReleaseDate());
        return dto;
    }
    
    /**
     * Convert ProductDTO sang Product Entity
     * @param dto: ProductDTO
     * @return Product entity
     */
    private Product convertToEntity(ProductDTO dto) {
        Product product = new Product();
        if (dto.getProductID() != null) {
            product.setProductID(dto.getProductID());
        }
        product.setProductName(dto.getProductName());
        product.setPrice(dto.getPrice());
        product.setQuantity(dto.getQuantity());
        product.setMaterial(dto.getMaterial());
        product.setReleaseDate(dto.getReleaseDate());
        return product;
    }
}
