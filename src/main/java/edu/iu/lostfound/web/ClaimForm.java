package edu.iu.lostfound.web;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ClaimForm {

    @NotBlank(message = "Ownership details are required.")
    @Size(
            max = 1500,
            message = "Ownership details must be 1500 characters or fewer."
    )
    private String ownershipDetails;

    public String getOwnershipDetails() {
        return ownershipDetails;
    }

    public void setOwnershipDetails(String ownershipDetails) {
        this.ownershipDetails = ownershipDetails;
    }
}
