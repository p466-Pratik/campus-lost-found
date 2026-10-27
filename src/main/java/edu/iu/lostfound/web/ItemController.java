
package edu.iu.lostfound.web;

import edu.iu.lostfound.data.*;
import edu.iu.lostfound.domain.*;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class ItemController {

 private final ItemRepository items;
 private final UserRepository users;

 public ItemController(
         ItemRepository items,
         UserRepository users
 ) {
  this.items = items;
  this.users = users;
 }

 @GetMapping("/")
 public String home() {
  return "redirect:/items";
 }

 @GetMapping("/items")
 public String browse(Model m, HttpSession s) {
  m.addAttribute(
          "items",
          items.findAllByOrderByIdDesc()
  );

  m.addAttribute(
          "loggedIn",
          s.getAttribute("userId") != null
  );

  m.addAttribute(
          "userName",
          s.getAttribute("userName")
  );

  boolean isAdmin = false;
  Long userId = (Long) s.getAttribute("userId");
  if (userId != null) {
   User currentUser = users.findById(userId).orElse(null);
   isAdmin = currentUser != null && currentUser.getRole() == User.Role.ADMIN;
  }
  m.addAttribute("isAdmin", isAdmin);

  return "items";
 }

 @GetMapping("/items/new")
 public String form(Model m, HttpSession s) {
  if (s.getAttribute("userId") == null) {
   return "redirect:/login";
  }

  m.addAttribute(
          "reportItemForm",
          new ReportItemForm()
  );

  return "report-item";
 }

 @PostMapping("/items")
 public String create(
         @Valid @ModelAttribute ReportItemForm f,
         BindingResult r,
         HttpSession s
 ) {
  Long uid = (Long) s.getAttribute("userId");

  if (uid == null) {
   return "redirect:/login";
  }

  if (r.hasErrors()) {
   return "report-item";
  }

  User finder = users.findById(uid).orElseThrow();

  items.save(
          new Item(
                  f.getName().trim(),
                  f.getDescription().trim(),
                  f.getLocationFound().trim(),
                  f.getDateFound(),
                  finder
          )
  );

  return "redirect:/items";
 }
}