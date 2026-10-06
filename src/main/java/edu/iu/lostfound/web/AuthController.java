
package edu.iu.lostfound.web;

import edu.iu.lostfound.data.UserRepository;
import edu.iu.lostfound.domain.User;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

 private final UserRepository users;
 private final PasswordEncoder encoder;

 public AuthController(
         UserRepository users,
         PasswordEncoder encoder
 ) {
  this.users = users;
  this.encoder = encoder;
 }

 @GetMapping("/register")
 public String registerForm(Model m) {
  m.addAttribute("registrationForm", new RegistrationForm());
  return "register";
 }

 @PostMapping("/register")
 public String register(
         @Valid @ModelAttribute RegistrationForm f,
         BindingResult r
 ) {
  if (users.existsByEmailIgnoreCase(f.getEmail())) {
   r.rejectValue(
           "email",
           "duplicate",
           "An account with this email already exists."
   );
  }

  if (r.hasErrors()) {
   return "register";
  }

  users.save(
          new User(
                  f.getName().trim(),
                  f.getEmail().trim().toLowerCase(),
                  encoder.encode(f.getPassword())
          )
  );

  return "redirect:/login?registered";
 }

 @GetMapping("/login")
 public String loginForm(Model m) {
  m.addAttribute("loginForm", new LoginForm());
  return "login";
 }

 @PostMapping("/login")
 public String login(
         @Valid @ModelAttribute LoginForm f,
         BindingResult r,
         HttpSession s
 ) {
  if (r.hasErrors()) {
   return "login";
  }

  User u = users.findByEmailIgnoreCase(f.getEmail())
          .orElse(null);

  if (u == null ||
          !encoder.matches(f.getPassword(), u.getPasswordHash())) {
   r.reject(
           "invalidCredentials",
           "Invalid email or password."
   );
   return "login";
  }

  s.setAttribute("userId", u.getId());
  s.setAttribute("userName", u.getName());

  return "redirect:/items";
 }

 @PostMapping("/logout")
 public String logout(HttpSession s) {
  s.invalidate();
  return "redirect:/items";
 }
}