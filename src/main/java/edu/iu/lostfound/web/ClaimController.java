package edu.iu.lostfound.web;

import edu.iu.lostfound.data.ClaimRepository;
import edu.iu.lostfound.data.ItemRepository;
import edu.iu.lostfound.data.UserRepository;
import edu.iu.lostfound.domain.Claim;
import edu.iu.lostfound.domain.Item;
import edu.iu.lostfound.domain.User;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class ClaimController {

    private final ClaimRepository claims;
    private final ItemRepository items;
    private final UserRepository users;

    public ClaimController(
            ClaimRepository claims,
            ItemRepository items,
            UserRepository users
    ) {
        this.claims = claims;
        this.items = items;
        this.users = users;
    }

    @GetMapping("/items/{itemId}/claim")
    public String claimForm(
            @PathVariable Long itemId,
            Model model,
            HttpSession session
    ) {
        Long userId = (Long) session.getAttribute("userId");

        if (userId == null) {
            return "redirect:/login";
        }

        Item item = items.findById(itemId).orElseThrow();

        if (item.getStatus() != Item.Status.AVAILABLE) {
            return "redirect:/items";
        }

        model.addAttribute("item", item);
        model.addAttribute("claimForm", new ClaimForm());

        return "claim-item";
    }

    @PostMapping("/items/{itemId}/claim")
    public String submitClaim(
            @PathVariable Long itemId,
            @Valid @ModelAttribute ClaimForm claimForm,
            BindingResult result,
            Model model,
            HttpSession session
    ) {
        Long userId = (Long) session.getAttribute("userId");

        if (userId == null) {
            return "redirect:/login";
        }

        Item item = items.findById(itemId).orElseThrow();

        if (item.getStatus() != Item.Status.AVAILABLE) {
            return "redirect:/items";
        }

        if (claims.existsByItemIdAndClaimantId(itemId, userId)) {
            result.reject(
                    "duplicateClaim",
                    "You have already submitted a claim for this item."
            );
        }

        if (result.hasErrors()) {
            model.addAttribute("item", item);
            return "claim-item";
        }

        User claimant = users.findById(userId).orElseThrow();

        claims.save(
                new Claim(
                        item,
                        claimant,
                        claimForm.getOwnershipDetails().trim()
                )
        );

        return "redirect:/claims/mine";
    }

    @GetMapping("/claims/mine")
    public String myClaims(
            Model model,
            HttpSession session
    ) {
        Long userId = (Long) session.getAttribute("userId");

        if (userId == null) {
            return "redirect:/login";
        }

        model.addAttribute(
                "claims",
                claims.findByClaimantIdOrderByIdDesc(userId)
        );

        return "my-claims";
    }
}
