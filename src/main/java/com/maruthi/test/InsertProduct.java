package com.maruthi.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.maruthi.entity.Product;

public class InsertProduct {

    public static void main(String[] args) {

        // Step 1: Create SessionFactory
        SessionFactory factory =
                new Configuration().configure().buildSessionFactory();

        // Step 2: Open Session
        Session session = factory.openSession();

        // Step 3: Begin Transaction
        Transaction tx = session.beginTransaction();

        // Step 4: Create Product objects
        Product p1 = new Product(1, "Laptop", 60000);
        Product p2 = new Product(2, "Mobile", 30000);
        Product p3 = new Product(3, "Headphones", 3000);
        Product p4 = new Product(4, "Keyboard", 1500);

        // Step 5: Save objects
        session.save(p1);
        session.save(p2);
        session.save(p3);
        session.save(p4);

        // Step 6: Commit transaction
        tx.commit();

        // Step 7: Close session & factory
        session.close();
        factory.close();

        System.out.println("✅ Products inserted successfully");
    }
}
