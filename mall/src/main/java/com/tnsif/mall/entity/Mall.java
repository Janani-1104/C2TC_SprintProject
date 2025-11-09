package com.tnsif.mall.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "mall")
public class Mall {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 7 fields
    private String name;
    private String ownerName;
    private String location;
    private int numberOfShops;
    private String contactNumber;
    private LocalDate establishedDate;
    private boolean active;

    public Mall() {}

    public Mall(String name, String ownerName, String location, int numberOfShops,
                String contactNumber, LocalDate establishedDate, boolean active) {
        this.name = name;
        this.ownerName = ownerName;
        this.location = location;
        this.numberOfShops = numberOfShops;
        this.contactNumber = contactNumber;
        this.establishedDate = establishedDate;
        this.active = active;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public int getNumberOfShops() { return numberOfShops; }
    public void setNumberOfShops(int numberOfShops) { this.numberOfShops = numberOfShops; }

    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }

    public LocalDate getEstablishedDate() { return establishedDate; }
    public void setEstablishedDate(LocalDate establishedDate) { this.establishedDate = establishedDate; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
