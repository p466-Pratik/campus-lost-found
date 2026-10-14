package edu.iu.lostfound.data;

import edu.iu.lostfound.domain.Claim;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClaimRepository extends JpaRepository<Claim, Long> {

    @EntityGraph(attributePaths = {"item"})
    List<Claim> findByClaimantIdOrderByIdDesc(Long claimantId);

    boolean existsByItemIdAndClaimantId(Long itemId, Long claimantId);
}