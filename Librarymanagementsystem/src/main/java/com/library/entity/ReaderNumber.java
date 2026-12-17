package com.library.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "readernumber")
public class ReaderNumber {
    // ATTRIBUTES
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // RELATIONS
    @ManyToOne
    @JoinColumn(name = "reader_id", nullable = false)
    private Reader reader;

    @Column(name = "phone_number", length = 20, nullable = false)
    private String phoneNumber;

    // CONSTRUCTORS
    public ReaderNumber() {
    }

    public ReaderNumber(Reader reader, String phoneNumber) {
        this.reader = reader;
        this.phoneNumber = phoneNumber;
    }

    // GETTERS & SETTERS
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Reader getReader() {
        return reader;
    }

    public void setReader(Reader reader) {
        this.reader = reader;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}