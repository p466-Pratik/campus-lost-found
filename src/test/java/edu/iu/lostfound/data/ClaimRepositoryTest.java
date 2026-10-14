package edu.iu.lostfound.data;

import edu.iu.lostfound.domain.Claim;
import edu.iu.lostfound.domain.Item;
import edu.iu.lostfound.domain.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class ClaimRepositoryTest {

    @Autowired
    ClaimRepository claimRepository;

    @Autowired
    ItemRepository itemRepository;

    @Autowired
    UserRepository userRepository;

    @Test
    void claimCanBeSavedAndLoadedForClaimant() {
        User finder = userRepository.save(
                new User("Finder", "finder-test@iu.edu", "hash")
        );

        User claimant = userRepository.save(
                new User("Claimant", "claimant-test@iu.edu", "hash")
        );

        Item item = itemRepository.save(
                new Item(
                        "Backpack",
                        "Black backpack",
                        "Wells Library",
                        LocalDate.of(2026, 10, 14),
                        finder
                )
        );

        claimRepository.save(
                new Claim(
                        item,
                        claimant,
                        "There is a blue keychain in the front pocket."
                )
        );

        var claims =
                claimRepository.findByClaimantIdOrderByIdDesc(claimant.getId());

        assertThat(claims).hasSize(1);
        assertThat(claims.get(0).getStatus())
                .isEqualTo(Claim.Status.PENDING);
        assertThat(claims.get(0).getItem().getName())
                .isEqualTo("Backpack");
    }
}
