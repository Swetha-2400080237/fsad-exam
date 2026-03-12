package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class App 
{
    public static void main(String[] args) 
    {
        // Load Hibernate Configuration
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Service.class);

        // Create SessionFactory
        SessionFactory sf = cfg.buildSessionFactory();

        // Open Session
        Session session = sf.openSession();

        // ------------------------------
        // I. Insert Record
        // ------------------------------
        Transaction tx = session.beginTransaction();

        Service s = new Service();
        s.setName("Laptop Repair");
        s.setDate(new Date());
        s.setStatus("Pending");
        s.setDescription("Laptop keyboard issue");

        session.save(s);

        System.out.println("Service Record Inserted Successfully");

        tx.commit();

        // ------------------------------
        // II. Update using HQL
        // ------------------------------
        Transaction tx2 = session.beginTransaction();

        String hql = "update Service set name=:name, status=:status where id=:id";

        Query query = session.createQuery(hql);
        query.setParameter("name", "Mobile Repair");
        query.setParameter("status", "Completed");
        query.setParameter("id", 1);

        int result = query.executeUpdate();

        System.out.println(result + " Record Updated Successfully");

        tx2.commit();

        // Close resources
        session.close();
        sf.close();
    }
}