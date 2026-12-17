package com.library;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Librarymanagementsystem {

    public static void main(String[] args) {
        System.out.println("Creating tables in the database");

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("LibraryPU");

        // INSEERts 

        System.out.println("Finished!");

        
        emf.close();
    }
}