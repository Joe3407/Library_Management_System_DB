package com.library;

import com.library.entity.Book;
import com.library.entity.Borrows;
import com.library.entity.Publisher;
import com.library.entity.Reader;
import com.library.entity.ReaderNumber;
import com.library.entity.Writes;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

public class DataDU {


    // Methods for Updating

    public static void updateReaderStatus(EntityManagerFactory emf,
            Integer readerId, String newStatus) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            Reader reader = em.find(Reader.class, readerId);
            if (reader != null) {
                reader.setStatus(newStatus);
                em.merge(reader);
                em.getTransaction().commit();
                System.out.println("Reader ID " + readerId + " status updated to: " + newStatus);
            } else {
                System.out.println("Reader not found with ID: " + readerId);
                em.getTransaction().rollback();
            }
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public static void updatePublisherAddress(EntityManagerFactory emf,
            Integer publisherId, String newAddress) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            Publisher pub = em.find(Publisher.class, publisherId);
            if (pub != null) {
                pub.setAddress(newAddress);
                em.merge(pub);
                em.getTransaction().commit();
                System.out.println("Publisher ID " + publisherId + " address updated to: " + newAddress);
            } else {
                System.out.println("Publisher not found with ID: " + publisherId);
                em.getTransaction().rollback();
            }
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public static void updateBookTitle(EntityManagerFactory emf,
            Integer bookId, String newTitle) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            Book book = em.find(Book.class, bookId);
            if (book != null) {
                book.setTitle(newTitle);
                em.merge(book);
                em.getTransaction().commit();
                System.out.println("Book ID " + bookId + " title updated to: " + newTitle);
            } else {
                System.out.println("Book not found with ID: " + bookId);
                em.getTransaction().rollback();
            }
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }


    // Methods for deleting


    public static void deleteBorrows(EntityManagerFactory emf, Long borrowId) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            Borrows borrow = em.find(Borrows.class, borrowId);
            if (borrow != null) {
                em.remove(borrow);
                em.getTransaction().commit();
                System.out.println("Borrows record deleted (ID: " + borrowId + ")");
            } else {
                System.out.println("Borrows record not found with ID: " + borrowId);
                em.getTransaction().rollback();
            }
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public static void deleteReaderNumber(EntityManagerFactory emf, Long readerNumberId) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            ReaderNumber rn = em.find(ReaderNumber.class, readerNumberId);
            if (rn != null) {
                em.remove(rn);
                em.getTransaction().commit();
                System.out.println("ReaderNumber deleted (ID: " + readerNumberId + ")");
            } else {
                System.out.println("ReaderNumber not found with ID: " + readerNumberId);
                em.getTransaction().rollback();
            }
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public static void deleteWrites(EntityManagerFactory emf, Long writesId) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            Writes writes = em.find(Writes.class, writesId);
            if (writes != null) {
                em.remove(writes);
                em.getTransaction().commit();
                System.out.println("Writes record deleted (ID: " + writesId + ")");
            } else {
                System.out.println("Writes record not found with ID: " + writesId);
                em.getTransaction().rollback();
            }
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    
    public static void deleteBook(EntityManagerFactory emf, Integer bookId) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            Book book = em.find(Book.class, bookId);
            if (book != null) {
                em.remove(book);
                em.getTransaction().commit();
                System.out.println("Book deleted (ID: " + bookId + ")");
            } else {
                System.out.println("Book not found with ID: " + bookId);
                em.getTransaction().rollback();
            }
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