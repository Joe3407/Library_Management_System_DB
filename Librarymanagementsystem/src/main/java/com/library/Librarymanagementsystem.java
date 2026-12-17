package com.library;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import com.library.entity.Author;
import com.library.entity.Book;
import com.library.entity.Publisher;
import com.library.entity.Reader;
import java.time.LocalDate;

public class Librarymanagementsystem {
   
    public static void main(String[] args) {
        // These 3 lines wake up Hibernate and create the tables!
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("LibraryPU");
        System.out.println("SUCCESS: Connected to Database and created tables!");
        //Data Seeding
        // Inserts Publisher Records
       Publisher pub1 = DataSeeder.insertPublisher(emf, "Dar El Shorouk", "info@shorouk.com", "Cairo, Egypt");
        Publisher pub2 = DataSeeder.insertPublisher(emf, "Penguin Random House", "contact@penguin.com", "New York, USA");
        
        //Insert Author Records
        Author auth1 = DataSeeder.insertAuthor(emf, "Naguib", "Mahfouz", "Egyptian novelist and 1988 Nobel Prize winner.");
        Author auth2 = DataSeeder.insertAuthor(emf, "Fyodor", "Dostoevsky", "Russian novelist known for Crime and Punishment.");
        
        //Insert Reader Records
        Reader reader1 = DataSeeder.insertReader(emf, "Ibrahim", "Ashraf", "Active",
               LocalDate.of(2024, 9, 1), LocalDate.of(2026, 1, 15));
        Reader reader2 = DataSeeder.insertReader(emf, "Youssef", "Amr", "Active",
                LocalDate.of(2025, 2, 10), LocalDate.of(2025, 10, 1));
        
        //Insert Book Records
        Book book1 = DataSeeder.insertBook(emf, "Palace Walk", 1956, "978-0385264655", pub1);
        Book book2 = DataSeeder.insertBook(emf, "Crime and Punishment", 1866, "978-0143058144", pub2);
        
        //Inserts ReaderNumbers Records
        DataSeeder.insertReaderNumber(emf, reader1, "01025570766");
        DataSeeder.insertReaderNumber(emf, reader2, "01024327725");
        
        //Inserts Writes Records
        DataSeeder.insertWrites(emf, book1, auth1);
        DataSeeder.insertWrites(emf, book2, auth2);
        
        //Inserts Borrows Records
        DataSeeder.insertBorrows(emf, book1, reader1);
        DataSeeder.insertBorrows(emf, book2, reader2);
        System.out.println("SUCCESS: Data seeding finished!");
        
        
        // Data updating
        DataDU.updateReaderStatus(emf, 2, "Inactive");
        DataDU.updatePublisherAddress(emf, 1, "Nasr City, Cairo, Egypt");

        // Data deletion 
        DataDU.deleteBorrows(emf, 2L);
        DataDU.deleteReaderNumber(emf, 2L);

        System.out.println("SUCCESS: Update and Delete operations finished!");
       
        emf.close();
    }
}