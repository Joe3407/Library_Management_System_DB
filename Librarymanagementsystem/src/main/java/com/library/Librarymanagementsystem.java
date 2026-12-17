package com.library;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Librarymanagementsystem {

    public static void main(String[] args) {
        // These 3 lines wake up Hibernate and create the tables!
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("LibraryPU");
        System.out.println("SUCCESS: Connected to Database and created tables!");
        emf.close();
    }
}