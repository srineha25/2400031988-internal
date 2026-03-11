package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo {
    public static void main(String[] args) {
        // Create Hibernate Session Factory
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();

        // I. Insert a new record
        insertCustomer(factory, "John Doe", "Premium Account", "Active");

        // II. Update fields based on ID
        updateCustomer(factory, 1, "John Updated", "Inactive");

        // Close the factory
        factory.close();
    }

    public static void insertCustomer(SessionFactory factory, String name, String desc, String status) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        CustomerAccount customer = new CustomerAccount();
        customer.setName(name);
        customer.setDescription(desc);
        customer.setDate(new Date()); // Current date
        customer.setStatus(status);

        session.save(customer);
        tx.commit();
        System.out.println("Inserted record with ID: " + customer.getId());
        session.close();
    }

    public static void updateCustomer(SessionFactory factory, int id, String newName, String newStatus) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        CustomerAccount customer = session.get(CustomerAccount.class, id);
        if (customer != null) {
            customer.setName(newName);
            customer.setStatus(newStatus);
            session.update(customer);
            tx.commit();
            System.out.println("Updated record with ID: " + id);
        } else {
            System.out.println("Customer with ID " + id + " not found.");
        }
        session.close();
    }
}
