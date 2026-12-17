package com.library.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

@Entity
@Table(name = "reader")
public class Reader {
    // ATTRIBUTES
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "reader_id")
    private Integer readerId;

    @Column(name = "first_name", length = 100, nullable = false)
    private String firstName;

    @Column(name = "last_name", length = 100, nullable = false)
    private String lastName;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "member_since")
    private LocalDate memberSince;

    @Column(name = "date_of_subscription")
    private LocalDate dateOfSubscription;

    // RELATIONS
    @OneToMany(mappedBy = "reader")
    private List<Borrows> borrows = new ArrayList<>();

    @OneToMany(mappedBy = "reader")
    private List<ReaderNumber> phoneNumbers = new ArrayList<>();

    // CONSTURCTORS
    public Reader() {}

    public Reader(String firstName, String lastName, String status,
                  LocalDate memberSince, LocalDate dateOfSubscription) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.status = status;
        this.memberSince = memberSince;
        this.dateOfSubscription = dateOfSubscription;
    }

    // GETTERS & SETTERS
    public Integer getReaderId() {
        return readerId;
    }

    public void setReaderId(Integer readerId) {
        this.readerId = readerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getMemberSince() {
        return memberSince;
    }

    public void setMemberSince(LocalDate memberSince) {
        this.memberSince = memberSince;
    }

    public LocalDate getDateOfSubscription() {
        return dateOfSubscription;
    }

    public void setDateOfSubscription(LocalDate dateOfSubscription) {
        this.dateOfSubscription = dateOfSubscription;
    }

    public List<Borrows> getBorrows() {
        return borrows;
    }

    public void setBorrows(List<Borrows> borrows) {
        this.borrows = borrows;
    }

    public List<ReaderNumber> getPhoneNumbers() {
        return phoneNumbers;
    }

    public void setPhoneNumbers(List<ReaderNumber> phoneNumbers) {
        this.phoneNumbers = phoneNumbers;
    }
}