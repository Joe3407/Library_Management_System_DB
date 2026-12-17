package com.library;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.entity.Borrows;
import com.library.entity.Publisher;
import com.library.entity.Reader;
import com.library.entity.ReaderNumber;
import com.library.entity.Writes;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import java.time.LocalDate;

public class DataSeeder {

    public static Publisher insertPublisher(EntityManagerFactory emf,
            String name, String email, String address) {
        EntityManager em = emf.createEntityManager();
        Publisher pub = new Publisher();
        try {
            em.getTransaction().begin();
            pub.setName(name);
            pub.setEmail(email);
            pub.setAddress(address);
            em.persist(pub);
            em.getTransaction().commit();
            System.out.println("Publisher inserted: " + name);
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
        return pub;
    }

    public static Author insertAuthor(EntityManagerFactory emf,
            String firstName, String lastName, String biography) {
        EntityManager em = emf.createEntityManager();
        Author auth = new Author();
        try {
            em.getTransaction().begin();
            auth.setFirstName(firstName);
            auth.setLastName(lastName);
            auth.setBiography(biography);
            em.persist(auth);
            em.getTransaction().commit();
            System.out.println("Author inserted: " + firstName + " " + lastName);
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
        return auth;
    }

    public static Reader insertReader(EntityManagerFactory emf,
            String firstName, String lastName, String status,
            LocalDate memberSince, LocalDate dateOfSubscription) {
        EntityManager em = emf.createEntityManager();
        Reader reader = new Reader();
        try {
            em.getTransaction().begin();
            reader.setFirstName(firstName);
            reader.setLastName(lastName);
            reader.setStatus(status);
            reader.setMemberSince(memberSince);
            reader.setDateOfSubscription(dateOfSubscription);
            em.persist(reader);
            em.getTransaction().commit();
            System.out.println("Reader inserted: " + firstName + " " + lastName);
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
        return reader;
    }

    public static Book insertBook(EntityManagerFactory emf,
            String title, Integer year, String isbn, Publisher publisher) {
        EntityManager em = emf.createEntityManager();
        Book book = new Book();
        try {
            em.getTransaction().begin();
            book.setTitle(title);
            book.setYear(year);
            book.setIsbn(isbn);
            book.setPublisher(publisher);
            em.persist(book);
            em.getTransaction().commit();
            System.out.println("Book inserted: " + title);
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
        return book;
    }

    public static void insertReaderNumber(EntityManagerFactory emf,
            Reader reader, String phoneNumber) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            ReaderNumber rn = new ReaderNumber();
            rn.setReader(reader);
            rn.setPhoneNumber(phoneNumber);
            em.persist(rn);
            em.getTransaction().commit();
            System.out.println("ReaderNumber inserted: " + phoneNumber);
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public static void insertWrites(EntityManagerFactory emf, Book book, Author author) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Writes writes = new Writes();
            writes.setBook(book);
            writes.setAuthor(author);
            em.persist(writes);
            em.getTransaction().commit();
            System.out.println("Writes inserted.");
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public static void insertBorrows(EntityManagerFactory emf, Book book, Reader reader) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Borrows borrows = new Borrows();
            borrows.setBook(book);
            borrows.setReader(reader);
            em.persist(borrows);
            em.getTransaction().commit();
            System.out.println("Borrows inserted.");
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
}