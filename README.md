# Product Inventory System - Spring Boot Application

## 📋 Mục lục
1. [Tổng quan dự án](#tổng-quan-dự-án)
2. [Cấu trúc dự án](#cấu-trúc-dự-án)
3. [Yêu cầu hệ thống](#yêu-cầu-hệ-thống)
4. [Cài đặt và chạy chương trình](#cài-đặt-và-chạy-chương-trình)
5. [Giải thích chi tiết từng file](#giải-thích-chi-tiết-từng-file)
6. [API Documentation](#api-documentation)
7. [Testing với Postman/curl](#testing-với-postmancurl)

---

## 🎯 Tổng quan dự án

Đây là một ứng dụng Spring Boot quản lý kho sản phẩm với các tính năng:
- **JWT Authentication**: Xác thực người dùng bằng JWT token
- **Role-based Authorization**: Phân quyền theo vai trò (admin, manager, analyst)
- **RESTful API**: CRUD operations cho Product
- **Spring Data JPA**: Truy cập database với Hibernate ORM
- **MySQL Database**: Lưu trữ dữ liệu

### Kiến trúc ứng dụng
```
Client (Postman/Browser)
    ↓ HTTP Request
Spring Security (JWT Filter)
    ↓
Controller Layer (REST Controllers)
    ↓
Service Layer (Business Logic)
    ↓
Repository Layer (Data Access)
    ↓
MySQL Database
```

---

## 📁 Cấu trúc dự án

```
product-inventory/
├── pom.xml                          # Maven dependencies
├── README.md                        # File này
├── database/
│   ├── init.sql                     # Script tạo database và dữ liệu mẫu
│   └── README.md                    # Hướng dẫn setup database
└── src/
    └── main/
        ├── java/
        │   └── com/fpt/productinventory/
        │       ├── ProductInventoryApplication.java  # Main class
        │       ├── config/
        │       │   └── SecurityConfig.java           # Spring Security config
        │       ├── controller/
        │       │   ├── AuthController.java          # Authentication endpoints
        │       │   └── ProductController.java       # Product CRUD endpoints
        │       ├── dto/
        │       │   ├── LoginRequest.java            # DTO cho login request
        │       │   ├── LoginResponse.java           # DTO cho login response
        │       │   ├── ProductDTO.java              # DTO cho Product (input)
        │       │   └── ProductResponseDTO.java      # DTO cho Product (output)
        │       ├── entity/
        │       │   ├── SystemAccounts.java          # Entity cho bảng SystemAccounts
        │       │   ├── Category.java                # Entity cho bảng Category
        │       │   └── Product.java                 # Entity cho bảng Product
        │       ├── repository/
        │       │   ├── SystemAccountsRepository.java # Repository cho SystemAccounts
        │       │   ├── CategoryRepository.java      # Repository cho Category
        │       │   └── ProductRepository.java        # Repository cho Product
        │       ├── security/
        │       │   └── JwtAuthenticationFilter.java # JWT filter
        │       ├── service/
        │       │   ├── AuthService.java             # Service xử lý authentication
        │       │   └── ProductService.java          # Service xử lý Product logic
        │       └── util/
        │           └── JwtUtil.java                 # Utility để tạo/validate JWT
        └── resources/
            └── application.properties               # Cấu hình ứng dụng
```

---

## 💻 Yêu cầu hệ thống

- **Java**: JDK 17 hoặc cao hơn
- **Maven**: 3.6+ (để build và quản lý dependencies)
- **MySQL**: 5.7+ hoặc 8.0+
- **IDE**: IntelliJ IDEA, Eclipse, hoặc VS Code (khuyến nghị IntelliJ IDEA)

---

## 🚀 Cài đặt và chạy chương trình

### Bước 1: Clone hoặc tải dự án
```bash
# Nếu dùng Git
git clone <repository-url>
cd product-inventory

# Hoặc giải nén file ZIP
```

### Bước 2: Tạo và setup database (SQL Server)

1. **Mở SQL Server (SSMS) và tạo database:**
   ```sql
   -- Mở SSMS, chọn New Query và chạy file database/init.sql
   -- File đã viết theo T-SQL (SQL Server)
   ```

2. **Hoặc chạy từng lệnh:**
   ```sql
   CREATE DATABASE IF NOT EXISTS summ2025productinventorydb;
   USE summ2025productinventorydb;
   -- Copy nội dung từ database/init.sql và chạy
   ```

### Bước 3: Cấu hình database trong application.properties

Mở file `src/main/resources/application.properties` và cập nhật thông tin kết nối SQL Server:

```properties
spring.datasource.username=sa          # Hoặc user SQL Server của bạn
spring.datasource.password=YourPassword# Password SQL Server của bạn
```

### Bước 4: Build và chạy ứng dụng

**Cách 1: Sử dụng Maven (Command Line)**
```bash
# Build project
mvn clean install

# Chạy ứng dụng
mvn spring-boot:run
```

**Cách 2: Sử dụng IDE (IntelliJ IDEA)**
1. Mở project trong IntelliJ IDEA
2. Đợi Maven download dependencies (tự động)
3. Tìm file `ProductInventoryApplication.java`
4. Click chuột phải → Run 'ProductInventoryApplication.main()'

**Cách 3: Chạy JAR file**
```bash
# Build JAR
mvn clean package

# Chạy JAR
java -jar target/product-inventory-1.0.0.jar
```

### Bước 5: Kiểm tra ứng dụng đã chạy

Mở browser và truy cập: `http://localhost:8080`

Hoặc kiểm tra log trong console, bạn sẽ thấy:
```
Started ProductInventoryApplication in X.XXX seconds
```

---

## 📚 Giải thích chi tiết từng file

### 1. pom.xml

File này định nghĩa tất cả dependencies (thư viện) mà project cần.

```xml
<?xml version="1.0" encoding="UTF-8"?>
```
- Khai báo đây là file XML version 1.0, encoding UTF-8

```xml
<parent>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-parent</artifactId>
    <version>3.2.0</version>
</parent>
```
- Kế thừa từ Spring Boot parent POM
- Tự động quản lý versions của các dependencies
- Version 3.2.0 là phiên bản Spring Boot được sử dụng

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>
```
- **spring-boot-starter-web**: Cung cấp Spring MVC, embedded Tomcat server
- Cho phép tạo RESTful APIs và web applications

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>
```
- **spring-boot-starter-data-jpa**: Cung cấp Spring Data JPA và Hibernate
- Cho phép làm việc với database thông qua ORM (Object-Relational Mapping)

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-security</artifactId>
</dependency>
```
- **spring-boot-starter-security**: Cung cấp Spring Security
- Xử lý authentication và authorization

```xml
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-api</artifactId>
    <version>0.12.3</version>
</dependency>
```
- **jjwt**: Thư viện để tạo và xác thực JWT tokens
- Version 0.12.3 là phiên bản mới nhất hỗ trợ Java 17+

---

### 2. ProductInventoryApplication.java

```java
@SpringBootApplication
public class ProductInventoryApplication {
```
- **@SpringBootApplication**: Kết hợp 3 annotations:
  - `@Configuration`: Đánh dấu đây là configuration class
  - `@EnableAutoConfiguration`: Tự động cấu hình Spring Boot
  - `@ComponentScan`: Tự động scan và load các components (@Service, @Repository, @Controller)

```java
public static void main(String[] args) {
    SpringApplication.run(ProductInventoryApplication.class, args);
}
```
- **main method**: Entry point của ứng dụng
- **SpringApplication.run()**: Khởi động Spring Boot application
  - Load tất cả beans, configurations
  - Start embedded Tomcat server (port 8080)
  - Kết nối database
  - Sẵn sàng nhận HTTP requests

---

### 3. Entity Classes

#### SystemAccounts.java

```java
@Entity
@Table(name = "SystemAccounts")
```
- **@Entity**: Đánh dấu đây là JPA entity (map với database table)
- **@Table**: Chỉ định tên table trong database

```java
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "AccountID")
private Integer accountID;
```
- **@Id**: Đánh dấu đây là primary key
- **@GeneratedValue**: Tự động generate giá trị ID
- **strategy = IDENTITY**: Sử dụng AUTO_INCREMENT của MySQL
- **@Column**: Map với cột trong database

```java
@Column(name = "Email", length = 255, nullable = false, unique = true)
private String email;
```
- **length = 255**: Độ dài tối đa của cột
- **nullable = false**: Không được null
- **unique = true**: Giá trị phải duy nhất

#### Product.java

```java
@ManyToOne(fetch = FetchType.EAGER)
@JoinColumn(name = "CategoryID", nullable = false)
private Category category;
```
- **@ManyToOne**: Quan hệ nhiều-một (nhiều Products thuộc một Category)
- **fetch = EAGER**: Load category ngay khi load product
- **@JoinColumn**: Tên cột foreign key trong bảng Product

---

### 4. Repository Interfaces

#### SystemAccountsRepository.java

```java
public interface SystemAccountsRepository extends JpaRepository<SystemAccounts, Integer> {
```
- **extends JpaRepository**: Kế thừa các method CRUD cơ bản:
  - `save(entity)`: Lưu entity
  - `findById(id)`: Tìm theo ID
  - `findAll()`: Lấy tất cả
  - `deleteById(id)`: Xóa theo ID
- **SystemAccounts**: Entity type
- **Integer**: Type của primary key

```java
Optional<SystemAccounts> findByEmail(String email);
```
- Spring Data JPA tự động tạo query từ tên method
- Tương đương SQL: `SELECT * FROM SystemAccounts WHERE Email = ?`
- **Optional**: Trả về Optional để tránh NullPointerException

#### ProductRepository.java

```java
@Query("SELECT p FROM Product p JOIN FETCH p.category")
List<Product> findAllWithCategory();
```
- **@Query**: Custom JPQL (Java Persistence Query Language) query
- **JOIN FETCH**: Load category cùng lúc với product (tránh N+1 problem)
- JPQL sử dụng tên entity và field, không phải table và column

```java
@Query("SELECT p FROM Product p JOIN FETCH p.category WHERE LOWER(p.productName) LIKE LOWER(CONCAT('%', :pattern, '%'))")
List<Product> searchByProductName(@Param("pattern") String pattern);
```
- **LIKE**: Tìm kiếm pattern matching
- **LOWER()**: Chuyển sang chữ thường (case-insensitive search)
- **CONCAT('%', :pattern, '%')**: Thêm % ở đầu và cuối (partial match)
- **@Param**: Bind parameter vào query

---

### 5. DTO Classes

#### LoginRequest.java

```java
@NotBlank(message = "Email is required")
@Email(message = "Email must be valid")
private String email;
```
- **@NotBlank**: Validation - không được null hoặc empty
- **@Email**: Validation - phải đúng format email
- **message**: Thông báo lỗi nếu validation fail

#### ProductDTO.java

```java
@Pattern(regexp = "^[A-Z][a-zA-Z0-9\\s]{2,50}$", 
         message = "ProductName must start with uppercase letter and be 3-51 characters")
private String productName;
```
- **@Pattern**: Validation bằng regex
- **^[A-Z]**: Bắt đầu bằng chữ hoa
- **[a-zA-Z0-9\\s]{2,50}**: 2-50 ký tự chữ, số hoặc khoảng trắng
- **\\s**: Escape cho khoảng trắng trong regex

```java
@DecimalMin(value = "0.01", message = "Price must be > 0")
private BigDecimal price;
```
- **@DecimalMin**: Giá trị tối thiểu là 0.01 (phải > 0)

---

### 6. JwtUtil.java

```java
@Value("${jwt.secret:MySecretKeyForJWTTokenGeneration12345678901234567890}")
private String secret;
```
- **@Value**: Inject giá trị từ application.properties
- **${jwt.secret:default}**: Lấy từ property, nếu không có thì dùng default

```java
private SecretKey getSigningKey() {
    byte[] keyBytes = secret.getBytes(StandardCharsets.UTF_8);
    return Keys.hmacShaKeyFor(keyBytes);
}
```
- Chuyển secret string thành SecretKey
- **HMAC-SHA**: Thuật toán để ký và xác thực JWT

```java
public String generateToken(String email, String role) {
    Date now = new Date();
    Date expiryDate = new Date(now.getTime() + expiration);
    
    return Jwts.builder()
            .subject(email)
            .claim("role", role)
            .issuedAt(now)
            .expiration(expiryDate)
            .signWith(getSigningKey())
            .compact();
}
```
- **Jwts.builder()**: Tạo JWT token builder
- **subject(email)**: Set email làm subject (người dùng)
- **claim("role", role)**: Thêm custom claim cho role
- **issuedAt**: Thời điểm tạo token
- **expiration**: Thời điểm hết hạn
- **signWith()**: Ký token bằng secret key
- **compact()**: Tạo token string

```java
public Claims getClaimsFromToken(String token) {
    return Jwts.parser()
            .verifyWith(getSigningKey())
            .build()
            .parseSignedClaims(token)
            .getPayload();
}
```
- **parser()**: Parse JWT token
- **verifyWith()**: Xác thực token bằng secret key
- **parseSignedClaims()**: Parse và verify signature
- **getPayload()**: Lấy claims (thông tin trong token)

---

### 7. AuthService.java

```java
@Autowired
private PasswordEncoder passwordEncoder;
```
- **PasswordEncoder**: Interface để hash và verify password
- Sử dụng BCryptPasswordEncoder (được config trong SecurityConfig)

```java
if (!passwordEncoder.matches(loginRequest.getPassword(), account.getPassword())) {
    throw new RuntimeException("Invalid email or password");
}
```
- **matches()**: So sánh password plain text với password đã hash
- BCrypt tự động verify password mà không cần decrypt

```java
private static final Map<Integer, String> ROLE_MAP = new HashMap<>();
static {
    ROLE_MAP.put(1, "admin");
    ROLE_MAP.put(2, "manager");
    ROLE_MAP.put(3, "analyst");
}
```
- Map role từ Integer (trong database) sang String (trong JWT)
- **static block**: Khởi tạo map khi class được load

```java
String role = ROLE_MAP.get(account.getRole());
if (role == null) {
    throw new RuntimeException("Access denied: Role not authorized");
}
```
- Nếu role không phải 1, 2, 3 thì không cấp token

---

### 8. ProductService.java

```java
@Transactional
public class ProductService {
```
- **@Transactional**: Tất cả methods trong class đều được wrap trong transaction
- Nếu có lỗi, tự động rollback

```java
public List<ProductResponseDTO> getAllProducts() {
    List<Product> products = productRepository.findAllWithCategory();
    return products.stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
}
```
- **findAllWithCategory()**: Lấy products và load category (JOIN FETCH)
- **stream()**: Chuyển List thành Stream để xử lý
- **map()**: Convert mỗi Product entity sang ProductResponseDTO
- **collect()**: Thu thập kết quả thành List

```java
public ProductResponseDTO createProduct(ProductDTO productDTO) {
    Category category = categoryRepository.findById(productDTO.getCategoryID())
            .orElseThrow(() -> new RuntimeException("Category not found"));
    
    Product product = convertToEntity(productDTO);
    product.setCategory(category);
    
    Product savedProduct = productRepository.save(product);
    return convertToDTO(productRepository.findByIdWithCategory(savedProduct.getProductID())
            .orElse(savedProduct));
}
```
- **findById().orElseThrow()**: Tìm category, nếu không có thì throw exception
- **save()**: Lưu product vào database
- Reload với category để đảm bảo có đầy đủ thông tin

---

### 9. Controllers

#### AuthController.java

```java
@RestController
@RequestMapping("/api/auth")
public class AuthController {
```
- **@RestController**: Kết hợp @Controller + @ResponseBody
- Tự động convert response thành JSON
- **@RequestMapping**: Base path cho tất cả endpoints

```java
@PostMapping
public ResponseEntity<?> login(@Valid @RequestBody LoginRequest loginRequest) {
```
- **@PostMapping**: Chỉ nhận POST requests
- **@Valid**: Kích hoạt validation cho LoginRequest
- **@RequestBody**: Parse JSON request body thành LoginRequest object
- **ResponseEntity<?>**: Wrapper cho HTTP response (status code + body)

```java
try {
    LoginResponse response = authService.login(loginRequest);
    return ResponseEntity.ok(response);
} catch (RuntimeException e) {
    return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
            .body("Authentication failed: " + e.getMessage());
}
```
- **ResponseEntity.ok()**: Status 200 OK
- **ResponseEntity.status()**: Set custom status code
- **HttpStatus.UNAUTHORIZED**: Status 401

#### ProductController.java

```java
@GetMapping
@PreAuthorize("hasAnyRole('admin', 'manager', 'analyst')")
public ResponseEntity<List<ProductResponseDTO>> getAllProducts() {
```
- **@GetMapping**: Chỉ nhận GET requests
- **@PreAuthorize**: Kiểm tra quyền truy cập trước khi vào method
- **hasAnyRole()**: Cho phép nếu user có một trong các roles

```java
@PostMapping
@PreAuthorize("hasAnyRole('admin', 'manager')")
public ResponseEntity<?> createProduct(@Valid @RequestBody ProductDTO productDTO) {
```
- Chỉ admin và manager mới được tạo product
- Analyst chỉ được đọc (GET), không được tạo/sửa/xóa

```java
@GetMapping("/{id}")
public ResponseEntity<?> getProductById(@PathVariable Integer id) {
```
- **@PathVariable**: Lấy giá trị từ URL path
- `/api/products/1` → id = 1

```java
@GetMapping("/search")
public ResponseEntity<List<ProductResponseDTO>> searchProducts(@RequestParam String q) {
```
- **@RequestParam**: Lấy giá trị từ query parameter
- `/api/products/search?q=laptop` → q = "laptop"

---

### 10. SecurityConfig.java

```java
@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {
```
- **@Configuration**: Đánh dấu đây là configuration class
- **@EnableWebSecurity**: Kích hoạt Spring Security
- **@EnableMethodSecurity**: Cho phép sử dụng @PreAuthorize

```java
@Bean
public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
}
```
- **@Bean**: Đăng ký PasswordEncoder vào Spring container
- Các class khác có thể @Autowired để sử dụng

```java
@Bean
public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http
        .csrf(csrf -> csrf.disable())
```
- **csrf.disable()**: Tắt CSRF protection
- Vì dùng JWT (stateless), không cần CSRF token

```java
.authorizeHttpRequests(auth -> auth
    .requestMatchers("/api/auth/**").permitAll()
    .anyRequest().authenticated()
)
```
- **permitAll()**: Cho phép tất cả truy cập endpoint `/api/auth/**`
- **authenticated()**: Các endpoint khác phải được authenticated

```java
.sessionManagement(session -> session
    .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
)
```
- **STATELESS**: Không tạo session
- Mỗi request phải có JWT token trong header

```java
.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
```
- Thêm JWT filter trước UsernamePasswordAuthenticationFilter
- Filter sẽ xác thực JWT token trước khi request đến controller

---

### 11. JwtAuthenticationFilter.java

```java
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
```
- **@Component**: Đăng ký vào Spring container
- **OncePerRequestFilter**: Đảm bảo filter chỉ chạy một lần cho mỗi request

```java
@Override
protected void doFilterInternal(HttpServletRequest request, 
                               HttpServletResponse response, 
                               FilterChain filterChain) {
```
- Method chính của filter
- Được gọi trước khi request đến controller

```java
String authHeader = request.getHeader("Authorization");
if (authHeader != null && authHeader.startsWith("Bearer ")) {
    String token = authHeader.substring(7);
```
- Lấy token từ header "Authorization"
- Format: "Bearer <token>"
- **substring(7)**: Bỏ phần "Bearer " (7 ký tự)

```java
if (jwtUtil.validateToken(token)) {
    String email = jwtUtil.getEmailFromToken(token);
    String role = jwtUtil.getRoleFromToken(token);
```
- Validate token
- Lấy email và role từ token

```java
SimpleGrantedAuthority authority = new SimpleGrantedAuthority("ROLE_" + role);
UsernamePasswordAuthenticationToken authentication = 
        new UsernamePasswordAuthenticationToken(
                email,
                null,
                Collections.singletonList(authority)
        );
```
- Tạo authentication object với role
- **ROLE_**: Spring Security yêu cầu prefix "ROLE_"
- **Collections.singletonList()**: Tạo list chứa một phần tử

```java
SecurityContextHolder.getContext().setAuthentication(authentication);
```
- Set authentication vào SecurityContext
- Spring Security sẽ sử dụng để kiểm tra quyền truy cập (@PreAuthorize)

```java
filterChain.doFilter(request, response);
```
- Tiếp tục filter chain
- Request sẽ được chuyển đến controller

---

### 12. application.properties

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/summ2025productinventorydb?useSSL=false&useUnicode=true&characterEncoding=UTF-8&serverTimezone=UTC
```
- **jdbc:mysql://**: Protocol để kết nối MySQL
- **localhost:3306**: Host và port của MySQL
- **summ2025productinventorydb**: Tên database
- **useSSL=false**: Tắt SSL (chỉ dùng trong development)
- **useUnicode=true**: Hỗ trợ Unicode
- **characterEncoding=UTF-8**: Encoding UTF-8
- **serverTimezone=UTC**: Timezone UTC

```properties
spring.jpa.hibernate.ddl-auto=update
```
- **update**: Tự động cập nhật schema khi có thay đổi
- Các giá trị khác: none, create, create-drop

```properties
spring.jpa.show-sql=true
```
- Hiển thị SQL queries trong console
- Hữu ích cho debugging

```properties
jwt.secret=MySecretKeyForJWTTokenGeneration12345678901234567890
```
- Secret key để ký JWT token
- Nên dùng key dài và phức tạp trong production

```properties
jwt.expiration=86400000
```
- Thời gian sống của token (milliseconds)
- 86400000 = 24 giờ

---

## 📡 API Documentation

### Base URL
```
http://localhost:8080
```

### 1. Authentication API

#### POST /api/auth
Đăng nhập và nhận JWT token.

**Request:**
```json
{
  "email": "manager@system.com",
  "password": "123456"
}
```

**Response (200 OK):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "role": "manager"
}
```

**Response (401 Unauthorized):**
```json
"Authentication failed: Invalid email or password"
```

---

### 2. Product API Endpoints

Tất cả endpoints đều yêu cầu JWT token trong header:
```
Authorization: Bearer <token>
```

#### GET /api/products
Lấy tất cả products với category info.

**Roles:** admin, manager, analyst

**Response (200 OK):**
```json
[
  {
    "productID": 1,
    "categoryID": 1,
    "categoryName": "Electronics",
    "quantity": 50,
    "releaseDate": "2024-01-15",
    "productName": "Smartphone Pro",
    "material": "Metal",
    "price": 999.99
  },
  ...
]
```

---

#### GET /api/products/{id}
Lấy product theo ID.

**Roles:** admin, manager, analyst

**Response (200 OK):**
```json
{
  "productID": 1,
  "categoryID": 1,
  "categoryName": "Electronics",
  "quantity": 50,
  "releaseDate": "2024-01-15",
  "productName": "Smartphone Pro",
  "material": "Metal",
  "price": 999.99
}
```

**Response (404 Not Found):**
```json
"Product not found"
```

---

#### POST /api/products
Tạo product mới.

**Roles:** admin, manager only

**Request:**
```json
{
  "categoryID": 1,
  "quantity": 100,
  "releaseDate": "2024-05-01",
  "productName": "New Product",
  "material": "Plastic",
  "price": 99.99
}
```

**Validation:**
- `productName`: Phải match regex `^[A-Z][a-zA-Z0-9\s]{2,50}$`
- `price`: Phải > 0
- `quantity`: Phải >= 0

**Response (201 Created):**
```json
{
  "productID": 8,
  "categoryID": 1,
  "categoryName": "Electronics",
  "quantity": 100,
  "releaseDate": "2024-05-01",
  "productName": "New Product",
  "material": "Plastic",
  "price": 99.99
}
```

**Response (400 Bad Request):**
```json
"Error creating product: Category not found"
```

---

#### PUT /api/products/{id}
Cập nhật product.

**Roles:** admin, manager only

**Request:**
```json
{
  "categoryID": 1,
  "quantity": 150,
  "releaseDate": "2024-05-01",
  "productName": "Updated Product",
  "material": "Metal",
  "price": 149.99
}
```

**Response (200 OK):**
```json
{
  "productID": 1,
  "categoryID": 1,
  "categoryName": "Electronics",
  "quantity": 150,
  "releaseDate": "2024-05-01",
  "productName": "Updated Product",
  "material": "Metal",
  "price": 149.99
}
```

---

#### DELETE /api/products/{id}
Xóa product.

**Roles:** admin, manager only

**Response (204 No Content):**
```
(No body)
```

**Response (404 Not Found):**
```json
"Product not found"
```

---

#### GET /api/products/search?q={query}
Tìm kiếm products theo tên.

**Roles:** admin, manager, analyst

**Example:**
```
GET /api/products/search?q=laptop
```

**Response (200 OK):**
```json
[
  {
    "productID": 2,
    "categoryID": 1,
    "categoryName": "Electronics",
    "quantity": 30,
    "releaseDate": "2024-02-20",
    "productName": "Laptop Ultra",
    "material": "Aluminum",
    "price": 1499.99
  }
]
```

---

## 🧪 Testing với Postman/curl

### 1. Đăng nhập và lấy token

**Postman:**
1. Method: POST
2. URL: `http://localhost:8080/api/auth`
3. Headers: `Content-Type: application/json`
4. Body (raw JSON):
```json
{
  "email": "manager@system.com",
  "password": "123456"
}
```

**curl:**
```bash
curl -X POST http://localhost:8080/api/auth \
  -H "Content-Type: application/json" \
  -d '{"email":"manager@system.com","password":"123456"}'
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "role": "manager"
}
```

---

### 2. Lấy tất cả products

**Postman:**
1. Method: GET
2. URL: `http://localhost:8080/api/products`
3. Headers:
   - `Authorization: Bearer <token>` (token từ bước 1)

**curl:**
```bash
curl -X GET http://localhost:8080/api/products \
  -H "Authorization: Bearer <token>"
```

---

### 3. Tạo product mới

**Postman:**
1. Method: POST
2. URL: `http://localhost:8080/api/products`
3. Headers:
   - `Authorization: Bearer <token>`
   - `Content-Type: application/json`
4. Body (raw JSON):
```json
{
  "categoryID": 1,
  "quantity": 50,
  "releaseDate": "2024-06-01",
  "productName": "New Smartphone",
  "material": "Glass",
  "price": 799.99
}
```

**curl:**
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Authorization: Bearer <token>" \
  -H "Content-Type: application/json" \
  -d '{
    "categoryID": 1,
    "quantity": 50,
    "releaseDate": "2024-06-01",
    "productName": "New Smartphone",
    "material": "Glass",
    "price": 799.99
  }'
```

---

### 4. Test với các roles khác nhau

**Admin (Full access):**
```bash
# Login as admin
TOKEN=$(curl -s -X POST http://localhost:8080/api/auth \
  -H "Content-Type: application/json" \
  -d '{"email":"admin@system.com","password":"123456"}' | jq -r '.token')

# Create product (allowed)
curl -X POST http://localhost:8080/api/products \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"categoryID":1,"quantity":10,"productName":"Test Product","price":99.99}'
```

**Analyst (Read only):**
```bash
# Login as analyst
TOKEN=$(curl -s -X POST http://localhost:8080/api/auth \
  -H "Content-Type: application/json" \
  -d '{"email":"analyst@system.com","password":"123456"}' | jq -r '.token')

# Get products (allowed)
curl -X GET http://localhost:8080/api/products \
  -H "Authorization: Bearer $TOKEN"

# Create product (forbidden - 403)
curl -X POST http://localhost:8080/api/products \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"categoryID":1,"quantity":10,"productName":"Test Product","price":99.99}'
```

---

## 🔒 Role-based Access Control

| Role | GET /api/products | POST /api/products | PUT /api/products | DELETE /api/products | Search |
|------|-------------------|-------------------|-------------------|----------------------|--------|
| admin | ✅ | ✅ | ✅ | ✅ | ✅ |
| manager | ✅ | ✅ | ✅ | ✅ | ✅ |
| analyst | ✅ | ❌ | ❌ | ❌ | ✅ |
| Others | ❌ (No token) | ❌ | ❌ | ❌ | ❌ |

---

## 🐛 Troubleshooting

### Lỗi: Cannot connect to SQL Server
```
com.microsoft.sqlserver.jdbc.SQLServerException: Login failed for user ...
```
**Giải pháp:** Kiểm tra username/password trong `application.properties` và đảm bảo SQL Server đang chạy port 1433

### Lỗi: Table doesn't exist
```
Table 'summ2025productinventorydb.SystemAccounts' doesn't exist
```
**Giải pháp:** Chạy script `database/init.sql` để tạo tables

### Lỗi: Port 8080 already in use
```
Web server failed to start. Port 8080 was already in use.
```
**Giải pháp:** 
- Đổi port trong `application.properties`: `server.port=8081`
- Hoặc tắt ứng dụng đang chạy trên port 8080

### Lỗi: JWT token expired
```
JWT token validation failed
```
**Giải pháp:** Đăng nhập lại để lấy token mới

### Lỗi: 403 Forbidden
```
Access Denied
```
**Giải pháp:** Kiểm tra role của user có đủ quyền không

---

## 📝 Notes

1. **Password Hashing**: Passwords trong database đã được hash bằng BCrypt. Để tạo password hash mới, sử dụng PasswordEncoder trong Spring Boot.

2. **JWT Token Expiration**: Token mặc định có thời gian sống 24 giờ. Có thể thay đổi trong `application.properties`.

3. **Database Schema**: Script `database/init.sql` tự động tạo database, tables và dữ liệu mẫu.

4. **Validation**: ProductName phải bắt đầu bằng chữ hoa và có 3-51 ký tự (regex: `^[A-Z][a-zA-Z0-9\s]{2,50}$`).

5. **Production**: Trước khi deploy production:
   - Đổi JWT secret key thành key phức tạp và dài hơn
   - Bật SSL cho database connection
   - Tắt `spring.jpa.show-sql`
   - Set `spring.jpa.hibernate.ddl-auto=none`

---

## 📚 Tài liệu tham khảo

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Security Documentation](https://spring.io/projects/spring-security)
- [Spring Data JPA Documentation](https://spring.io/projects/spring-data-jpa)
- [JWT.io](https://jwt.io/)
- [MySQL Documentation](https://dev.mysql.com/doc/)

---

## 👨‍💻 Tác giả

Dự án được xây dựng dựa trên yêu cầu từ Chapter 06 - Spring Web Development và Chapter 08 - Spring JDBC, Spring ORM.

---

## 📄 License

Dự án này được tạo cho mục đích học tập.
