
package edu.iu.lostfound.web;

import jakarta.validation.constraints.*;

public class RegistrationForm {

 @NotBlank(message = "Name is required.")
 private String name;

 @NotBlank(message = "Email is required.")
 @Email(message = "Enter a valid email address.")
 private String email;

 @NotBlank(message = "Password is required.")
 @Size(
         min = 6,
         message = "Password must be at least 6 characters."
 )
 private String password;

 public String getName() {
  return name;
 }

 public void setName(String v) {
  name = v;
 }

 public String getEmail() {
  return email;
 }

 public void setEmail(String v) {
  email = v;
 }

 public String getPassword() {
  return password;
 }

 public void setPassword(String v) {
  password = v;
 }
}