
package edu.iu.lostfound.data;

import edu.iu.lostfound.domain.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(
        replace = AutoConfigureTestDatabase.Replace.NONE
)
class ItemRepositoryTest {

    @Autowired
    ItemRepository items;

    @Autowired
    UserRepository users;

    @Test
    void savedItemCanBeReadBack() {
        User u = users.save(
                new User(
                        "Jordan",
                        "jordan@iu.edu",
                        "hash"
                )
        );

        Item saved = items.save(
                new Item(
                        "Backpack",
                        "Black backpack",
                        "Wells Library",
                        LocalDate.of(2026, 10, 5),
                        u
                )
        );

        assertThat(saved.getId()).isNotNull();

        assertThat(items.findAllByOrderByIdDesc())
                .extracting(Item::getName)
                .contains("Backpack");
    }
}