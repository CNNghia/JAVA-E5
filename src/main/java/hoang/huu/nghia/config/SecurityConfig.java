package hoang.huu.nghia.config;

import hoang.huu.nghia.security.JwtAuthenticationFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * Configuration class cho Spring Security
 * @Configuration: Đánh dấu đây là configuration class
 * @EnableWebSecurity: Kích hoạt Spring Security
 * @EnableMethodSecurity: Cho phép sử dụng @PreAuthorize trong controllers
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {
    
    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter; // Filter để xác thực JWT
    
    /**
     * Bean để encode password
     * BCrypt: Thuật toán hash password an toàn
     * 
     * @return PasswordEncoder instance
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(); // Sử dụng BCrypt để hash password
    }
    
    /**
     * Cấu hình SecurityFilterChain
     * Định nghĩa các rules về authentication và authorization
     * 
     * @param http: HttpSecurity object để cấu hình
     * @return SecurityFilterChain
     * @throws Exception nếu có lỗi trong quá trình cấu hình
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // Tắt CSRF protection vì chúng ta dùng JWT (stateless)
            .csrf(csrf -> csrf.disable())
            
            // Cấu hình authorization rules
            .authorizeHttpRequests(auth -> auth
                // Cho phép tất cả truy cập endpoint đăng nhập
                .requestMatchers("/api/auth/**").permitAll()
                // Tất cả các request khác phải được authenticated
                .anyRequest().authenticated()
            )
            
            // Không tạo session (stateless - mỗi request phải có JWT token)
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            
            // Thêm JWT filter trước UsernamePasswordAuthenticationFilter
            // Filter sẽ xác thực JWT token trước khi request đến controller
            .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
        
        return http.build();
    }
}
