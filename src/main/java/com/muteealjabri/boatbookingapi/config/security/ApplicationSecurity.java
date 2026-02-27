package com.muteealjabri.boatbookingapi.config.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

@Configuration
public class ApplicationSecurity {

    @Bean
    public UserDetailsManager userDetailsManager(DataSource dataSource){
        JdbcUserDetailsManager jdbcUserDetailsManager =new JdbcUserDetailsManager(dataSource);


            // 1. استعلام جلب المستخدم (يجب إرجاع: username, password, enabled)
            // نستخدم email كـ username لأن Spring يحتاجه بهذا الاسم برمجياً
            jdbcUserDetailsManager.setUsersByUsernameQuery(
                    "select email, password, enabled from users where email=?");

            // 2. استعلام جلب الصلاحيات (يجب إرجاع: username, authority)
            // نربط جدول الأدوار بجدول المستخدمين عن طريق الـ ID لنصل إلى الإيميل
            jdbcUserDetailsManager.setAuthoritiesByUsernameQuery(
                    "select u.email, r.role " +
                            "from roles r " +
                            "inner join users u on r.user_id = u.id " +
                            "where u.email = ?");




        return jdbcUserDetailsManager;
    }
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
        http.authorizeHttpRequests(configure -> {

//            configure.requestMatchers("/api/admin/**").hasRole("ADMIN") // 1. التحقق أولاً من الأدمن
//                    .requestMatchers("/api/**").authenticated()        // 2. ثم طلب تسجيل الدخول للبقية
//                    .anyRequest().permitAll();                         // 3. أي شيء آخر متاح للكل
            configure
                    .requestMatchers(HttpMethod.GET,"/api/users/test").permitAll()
                    .requestMatchers(HttpMethod.GET,"/api/users/login").hasRole("EMPLOYEE")
                    .requestMatchers(HttpMethod.POST,"/api/users/register").hasRole("EMPLOYEE")
                    .requestMatchers(HttpMethod.POST,"/api/users/").hasRole("MANAGER")
                    .requestMatchers(HttpMethod.GET,"/api/users/**").hasRole("EMPLOYEE")
                    .requestMatchers(HttpMethod.PUT,"/api/users").hasRole("MANAGER")
                    .requestMatchers(HttpMethod.DELETE,"/api/users/**").hasRole("ADMIN");
        });

        // Use Http Basic Authentication
        http.httpBasic(Customizer.withDefaults());
        // disable Cross Site Request Forgery
        http.csrf(csrf->csrf.disable());

        return http.build();

    }
}
