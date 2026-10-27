package edu.iu.lostfound.web;

import edu.iu.lostfound.data.ClaimRepository;
import edu.iu.lostfound.data.ItemRepository;
import edu.iu.lostfound.data.UserRepository;
import edu.iu.lostfound.domain.Claim;
import edu.iu.lostfound.domain.Item;
import edu.iu.lostfound.domain.User;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/claims")
public class AdminClaimController {

    private final ClaimRepository claims;
    private final ItemRepository items;
    private final UserRepository users;

    public AdminClaimController(ClaimRepository claims, ItemRepository items, UserRepository users) {
        this.claims = claims;
        this.items = items;
        this.users = users;
    }

    @GetMapping
    public String list(Model model, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/items";
        model.addAttribute("claims", claims.findAllByOrderByIdDesc());
        return "admin-claims";
    }

    @GetMapping("/{id}")
    public String review(@PathVariable Long id, Model model, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/items";
        Claim claim = claims.findOneById(id).orElseThrow();
        model.addAttribute("claim", claim);
        model.addAttribute("decisionForm", new AdminDecisionForm());
        return "admin-claim-review";
    }

    @PostMapping("/{id}")
    public String decide(@PathVariable Long id,
                         @ModelAttribute AdminDecisionForm form,
                         HttpSession session) {
        if (!isAdmin(session)) return "redirect:/items";

        Claim claim = claims.findOneById(id).orElseThrow();
        String response = form.getResponse() == null ? "" : form.getResponse().trim();

        switch (form.getAction()) {
            case "approve" -> {
                if (claim.getItem().getStatus() == Item.Status.AVAILABLE) {
                    claim.approve(response);
                    claim.getItem().markClaimed();
                    items.save(claim.getItem());
                    claims.save(claim);
                }
            }
            case "decline" -> {
                claim.decline(response);
                claims.save(claim);
            }
            case "more-info" -> {
                if (response.isBlank()) response = "Please provide more identifying information.";
                claim.requestMoreInfo(response);
                claims.save(claim);
            }
        }

        return "redirect:/admin/claims";
    }

    private boolean isAdmin(HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) return false;
        User user = users.findById(userId).orElse(null);
        return user != null && user.getRole() == User.Role.ADMIN;
    }
}
