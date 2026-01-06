package com.maruthi.test;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.maruthi.entity.Product;

public class HQLDemo {

    public static void main(String[] args) {

        SessionFactory factory =
                new Configuration().configure().buildSessionFactory();

        Session session = factory.openSession();

        // ===============================
        // 1️⃣ BASIC HQL (SELECT ALL)
        // ===============================
        System.out.println("---- ALL PRODUCTS ----");
        List<Product> allProducts =
                session.createQuery("from Product", Product.class)
                       .getResultList();

        for (Product p : allProducts) {
            System.out.println(p.getId() + " " + p.getName() + " " + p.getPrice());
        }

        // ===============================
        // 2️⃣ SORTING (ORDER BY price DESC)
        // ===============================
        System.out.println("\n---- SORT BY PRICE DESC ----");
        List<Product> sortedProducts =
                session.createQuery(
                        "from Product order by price desc", Product.class)
                       .getResultList();

        for (Product p : sortedProducts) {
            System.out.println(p.getName() + " " + p.getPrice());
        }

        // ===============================
        // 3️⃣ PAGINATION (FIRST 2 RECORDS)
        // ===============================
        System.out.println("\n---- PAGINATION (FIRST 2 PRODUCTS) ----");
        List<Product> paginatedProducts =
                session.createQuery("from Product", Product.class)
                       .setFirstResult(0)
                       .setMaxResults(2)
                       .getResultList();

        for (Product p : paginatedProducts) {
            System.out.println(p.getName() + " " + p.getPrice());
        }

        // ===============================
        // 4️⃣ AGGREGATE FUNCTIONS
        // ===============================

        // COUNT
        Long count =
                session.createQuery(
                        "select count(p) from Product p", Long.class)
                       .getSingleResult();
        System.out.println("\nTotal Products = " + count);

        // SUM
        Double sum =
                session.createQuery(
                        "select sum(p.price) from Product p", Double.class)
                       .getSingleResult();
        System.out.println("Total Price = " + sum);

        // MAX
        Double max =
                session.createQuery(
                        "select max(p.price) from Product p", Double.class)
                       .getSingleResult();
        System.out.println("Max Price = " + max);

        // MIN
        Double min =
                session.createQuery(
                        "select min(p.price) from Product p", Double.class)
                       .getSingleResult();
        System.out.println("Min Price = " + min);

        session.close();
        factory.close();
    }
}
