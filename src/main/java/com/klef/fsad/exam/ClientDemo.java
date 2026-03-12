package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class ClientDemo {

    private static SessionFactory sessionFactory;

    public static void main(String[] args) throws Exception {
        // Initialize Hibernate session factory
        sessionFactory = new Configuration().configure().buildSessionFactory();

        Scanner sc = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        while (true) {
            System.out.println("\n--- Library Management ---");
            System.out.println("1. Insert Library");
            System.out.println("2. Delete Library");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            if (choice == 1) {
                Library lib = new Library();

                System.out.print("Enter Name: ");
                lib.setName(sc.nextLine());

                System.out.print("Enter Description: ");
                lib.setDescription(sc.nextLine());

                System.out.print("Enter Status: ");
                lib.setStatus(sc.nextLine());

                System.out.print("Enter Date (yyyy-MM-dd): ");
                String dateStr = sc.nextLine();
                Date date = sdf.parse(dateStr);
                lib.setDate(date);

                insertLibrary(lib);
                System.out.println("Library record inserted successfully!");

            } else if (choice == 2) {
                System.out.print("Enter Library ID to delete: ");
                int id = sc.nextInt();
                sc.nextLine();
                deleteLibrary(id);

            } else if (choice == 3) {
                System.out.println("Exiting...");
                sessionFactory.close();
                sc.close();
                break;

            } else {
                System.out.println("Invalid choice!");
            }
        }
    }

    // Method to insert library record
    private static void insertLibrary(Library lib) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();
        session.save(lib);
        tx.commit();
        session.close();
    }

    // Method to delete library record by ID
    private static void deleteLibrary(int id) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();

        Library lib = session.get(Library.class, id);
        if (lib != null) {
            session.delete(lib);
            System.out.println("Deleted Library with ID " + id);
        } else {
            System.out.println("Library not found with ID " + id);
        }

        tx.commit();
        session.close();
    }
}