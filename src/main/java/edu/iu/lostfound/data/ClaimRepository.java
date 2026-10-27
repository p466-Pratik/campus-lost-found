package edu.iu.lostfound.data;

import edu.iu.lostfound.domain.Claim;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ClaimRepository extends JpaRepository<Claim, Llong> {

    @EntityGraph(attributePaths = {"item"})
    List<Claim> findByClaimantIdOrderByIdDesc(Long claimantId);

    @EntityGraph(attributePaths = {"item", "claimant"})
    List<Claim> findAllByOrderByIdDesc();

    @EntityGraph(attributePaths = {"item", "claimant"})
    Optional<Claim> findOneById(Long id);

    boolean existsByItemIdAndClaimantId(Long itemId, Long claimantId);
}
