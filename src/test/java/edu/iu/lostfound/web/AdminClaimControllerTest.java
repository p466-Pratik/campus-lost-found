package edu.iu.lostfound.web;

import edu.iu.lostfound.data.UserRepository;
import edu.iu.lostfound.domain.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@SpringBootTest
@AutoConfigureMockMvc
class AdminClaimControllerTest {

    @Autowired MockMvc mockMvc;
    @Autowired UserRepository users;
    @Autowired PasswordEncoder encoder;

    @Test
    void adminCanOpenClaimReviewList() throws Exception {
        User admin = users.findByEmailIgnoreCase("admin-test@iu.edu")
                .orElseGet(() -> users.save(new User(
                        "Admin Test",
                        "admin-test@iu.edu",
                        encoder.encode("password"),
                        User.Role.ADMIN
                )));

        mockMvc.perform(get("/admin/claims")
                        .sessionAttr("userId", admin.getId()))
                .andExpect(status().isOk())
                .andExpect(view().name("admin-claims"));
    }
}
