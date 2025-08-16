package com.alura.forohub.config;

import com.alura.forohub.domain.course.Course;
import com.alura.forohub.domain.course.CourseRepository;
import com.alura.forohub.domain.user.Role;
import com.alura.forohub.domain.user.User;
import com.alura.forohub.domain.user.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataLoader {

  @Bean
  CommandLineRunner seed(UserRepository users, CourseRepository courses, PasswordEncoder encoder) {
    return args -> {
      if (users.count() == 0) {
        users.save(User.builder()
            .name("Admin")
            .email("admin@foro.com")
            .password(encoder.encode("admin123"))
            .role(Role.ADMIN)
            .build());
      }
      if (courses.count() == 0) {
        courses.save(Course.builder().name("Java y Spring").category("Backend").build());
        courses.save(Course.builder().name("HTTP en la web").category("Web").build());
      }
    };
  }
}
