package edu.iu.lostfound.domain;

import jakarta.persistence.*;

@Entity
@Table(
        name = "claims",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_claim_item_claimant",
                columnNames = {"item_id", "claimant_id"}
        )
)
public class Claim {

    public enum Status {
        PENDING,
        MORE_INFO_REQUESTED,
        APPROVED,
        DECLINED
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "item_id", nullable = false)
    private Item item;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "claimant_id", nullable = false)
    private User claimant;

    @Column(name = "ownership_details", nullable = false, length = 1500)
    private String ownershipDetails;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.PENDING;

    @Column(name = "admin_response", length = 1500)
    private String adminResponse;

    protected Claim() {}

    public Claim(Item item, User claimant, String ownershipDetails) {
        this.item = item;
        this.claimant = claimant;
        this.ownershipDetails = ownershipDetails;
        this.status = Status.PENDING;
    }

    public Long getId() {
        return id;
    }

    public Item getItem() {
        return item;
    }

    public User getClaimant() {
        return claimant;
    }

    public String getOwnershipDetails() {
        return ownershipDetails;
    }

    public Status getStatus() {
        return status;
    }

    public String getAdminResponse() {
        return adminResponse;
    }

    public void approve(String response) {
        this.status = Status.APPROVED;
        this.adminResponse = response;
    }

    public void decline(String response) {
        this.status = Status.DECLINED;
        this.adminResponse = response;
    }

    public void requestMoreInfo(String response) {
        this.status = Status.MORE_INFO_REQUESTED;
        this.adminResponse = response;
    }
}
