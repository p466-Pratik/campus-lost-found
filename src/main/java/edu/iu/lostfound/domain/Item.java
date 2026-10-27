package edu.iu.lostfound.domain;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "items")
public class Item {

  public enum Status {
    AVAILABLE,
    CLAIMED
  }

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String name;

  @Column(nullable = false, length = 1000)
  private String description;

  @Column(name = "location_found", nullable = false)
  private String locationFound;

  @Column(name = "date_found", nullable = false)
  private LocalDate dateFound;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private Status status = Status.AVAILABLE;

  @ManyToOne(optional = false, fetch = FetchType.LAZY)
  @JoinColumn(name = "finder_id", nullable = false)
  private User finder;

  protected Item() {
  }

  public Item(
          String name,
          String description,
          String locationFound,
          LocalDate dateFound,
          User finder
  ) {
    this.name = name;
    this.description = description;
    this.locationFound = locationFound;
    this.dateFound = dateFound;
    this.finder = finder;
  }

  public Long getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public String getDescription() {
    return description;
  }

  public String getLocationFound() {
    return locationFound;
  }

  public LocalDate getDateFound() {
    return dateFound;
  }

  public Status getStatus() {
    return status;
  }

  public User getFinder() {
    return finder;
  }

  public void markClaimed() {
    this.status = Status.CLAIMED;
  }
}