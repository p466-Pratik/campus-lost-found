package edu.iu.lostfound.web;

import edu.iu.lostfound.data.*;
import edu.iu.lostfound.domain.*;
import org.junit.jupiter.api.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ItemControllerTest {

    @Autowired
    MockMvc mvc;

    @Autowired
    UserRepository users;

    @Autowired
    ItemRepository items;

    @BeforeEach
    void setup() {
        items.deleteAll();
        users.deleteAll();
    }

    @Test
    void browsePageDisplaysPersistedItem() throws Exception {
        User u = users.save(
                new User(
                        "Alex",
                        "alex@iu.edu",
                        "hash"
                )
        );

        items.save(
                new Item(
                        "Black Water Bottle",
                        "Black insulated bottle",
                        "Luddy Hall",
                        LocalDate.of(2026, 10, 5),
                        u
                )
        );

        mvc.perform(get("/items"))
                .andExpect(status().isOk())
                .andExpect(view().name("items"))
                .andExpect(model().attributeExists("items"))
                .andExpect(
                        content().string(
                                containsString("Black Water Bottle")
                        )
                );
    }
}