package com.library.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "publisher")
public class Publisher {
    // ATTRIBUTES
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "publisher_id")
    private Integer publisherId;

    @Column(name = "name", length = 100, nullable = false)
    private String name;

    @Column(name = "email", length = 100, unique = true)
    private String email;

    @Column(name = "address", length = 100)
    private String address;

    // RELATIONS
    @OneToMany(mappedBy = "publisher")
    private java.util.List<Book> books = new java.util.ArrayList<>();

    // CONSTURCTORS
    public Publisher() {
    }

    public Publisher(String name, String email, String address) {
        this.name = name;
        this.email = email;
        this.address = address;
    }

    // GETTERS & SETTERS
    public Integer getPublisherId() {
        return publisherId;
    }

    public void setPublisherId(Integer publisherId) {
        this.publisherId = publisherId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}