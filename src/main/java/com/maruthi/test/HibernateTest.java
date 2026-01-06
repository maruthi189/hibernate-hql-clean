package com.maruthi.test;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateTest {

    public static void main(String[] args) {

        try {
            SessionFactory factory =
                new Configuration().configure().buildSessionFactory();

            System.out.println("✅ Hibernate started successfully");

            factory.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
