package com.klu.hibernate;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class ClientDemo {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product p = new Product();
        p.setName("Laptop");
        p.setDescription("Dell Laptop");
        p.setPrice(50000);
        p.setQuantity(5);

        session.save(p);

        tx.commit();
        session.close();

        System.out.println("Product inserted successfully");
    }
}