package edu.iu.lostfound;

import edu.iu.lostfound.data.UserRepository;
import edu.iu.lostfound.domain.User;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class LostFoundApplication {
  public static void main(String[] args) {
    SpringApplication.run(LostFoundApplication.class, args);
  }
  @Bean
  PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }
  @Bean
  CommandLineRunner createAdmin(UserRepository users, PasswordEncoder encoder) {
    return args -> {
      if (!users.existsByEmailIgnoreCase("lostfound-admin@iu.edu")) {
        users.save(new User(
                "Lost & Found Admin",
                "lostfound-admin@iu.edu",
                encoder.encode("admin123"),
                User.Role.ADMIN
        ));
      }
    };
  }
}
