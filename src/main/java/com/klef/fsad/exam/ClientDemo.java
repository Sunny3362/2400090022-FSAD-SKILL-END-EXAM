package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Scanner;

public class ClientDemo {
    public static void main(String[] args) {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();

        Scanner scanner = new Scanner(System.in);

        System.out.println("Choose an operation: \n1. Insert a new record \n2. View a record by ID");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                insertRecord(factory, scanner);
                break;
            case 2:
                viewRecord(factory, scanner);
                break;
            default:
                System.out.println("Invalid choice.");
        }

        factory.close();
        scanner.close();
    }

    private static void insertRecord(SessionFactory factory, Scanner scanner) {
        Session session = factory.openSession();
        Transaction transaction = session.beginTransaction();

        Course course = new Course();

        System.out.println("Enter course name:");
        course.setName(scanner.next());

        System.out.println("Enter course description:");
        course.setDescription(scanner.next());

        System.out.println("Enter course date (yyyy-mm-dd):");
        course.setDate(java.sql.Date.valueOf(scanner.next()));

        System.out.println("Enter course status:");
        course.setStatus(scanner.next());

        session.save(course);
        transaction.commit();
        session.close();

        System.out.println("Course record inserted successfully.");
    }

    private static void viewRecord(SessionFactory factory, Scanner scanner) {
        Session session = factory.openSession();

        System.out.println("Enter course ID:");
        int id = scanner.nextInt();

        Course course = session.get(Course.class, id);
        if (course != null) {
            System.out.println("Course Details:");
            System.out.println("ID: " + course.getId());
            System.out.println("Name: " + course.getName());
            System.out.println("Description: " + course.getDescription());
            System.out.println("Date: " + course.getDate());
            System.out.println("Status: " + course.getStatus());
        } else {
            System.out.println("Course not found.");
        }

        session.close();
    }
}