package com.library.entity;

import jakarta.persistence.*;
import java.util.List;
import java.util.ArrayList;

@Entity
@Table(name = "book")
public class Book {
    // ATTRIBUTES
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "book_id")
    private Integer bookId;

    @Column(name = "title", length = 200, nullable = false)
    private String title;

    @Column(name = "year", nullable = false)
    private Integer year;

    @Column(name = "isbn", length = 20, nullable = false, unique = true)
    private String isbn;

    
    // RELATIONS
    @ManyToOne
    @JoinColumn(name = "publisher_id")
    private Publisher publisher;

    @OneToMany(mappedBy = "book")
    private List<Writes> writes = new ArrayList<>();

    @OneToMany(mappedBy = "book")
    private List<Borrows> borrows = new ArrayList<>();

    // CONSTURCTORS
    public Book() {}

    public Book(String title, Integer year, String isbn, Publisher publisher) {
        this.title = title;
        this.year = year;
        this.isbn = isbn;
        this.publisher = publisher;
    }

    
    // GETTERS & SETTERS
    public Integer getBookId() {
        return bookId;
    }

    public void setBookId(Integer bookId) {
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Publisher getPublisher() {
        return publisher;
    }

    public void setPublisher(Publisher publisher) {
        this.publisher = publisher;
    }

    public List<Writes> getWrites() {
        return writes;
    }

    public void setWrites(List<Writes> writes) {
        this.writes = writes;
    }

    public List<Borrows> getBorrows() {
        return borrows;
    }

    public void setBorrows(List<Borrows> borrows) {
        this.borrows = borrows;
    }
}