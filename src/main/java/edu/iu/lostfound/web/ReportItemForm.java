
package edu.iu.lostfound.web;

import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class ReportItemForm {

 @NotBlank(message = "Item name is required.")
 @Size(max = 100)
 private String name;

 @NotBlank(message = "Description is required.")
 @Size(max = 1000)
 private String description;

 @NotBlank(message = "Location is required.")
 @Size(max = 150)
 private String locationFound;

 @NotNull(message = "Date found is required.")
 @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
 private LocalDate dateFound;

 public String getName() {
  return name;
 }

 public void setName(String v) {
  name = v;
 }

 public String getDescription() {
  return description;
 }

 public void setDescription(String v) {
  description = v;
 }

 public String getLocationFound() {
  return locationFound;
 }

 public void setLocationFound(String v) {
  locationFound = v;
 }

 public LocalDate getDateFound() {
  return dateFound;
 }

 public void setDateFound(LocalDate v) {
  dateFound = v;
 }
}