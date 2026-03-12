package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // I. Insert record using persistent object
        Service s = new Service();
        s.setName("Laptop Repair");
        s.setDate(new Date());
        s.setStatus("Pending");
        s.setDescription("Laptop not starting");

        session.save(s);

        System.out.println("Service Record Inserted");

        tx.commit();

        // II. Update using HQL with named parameters
        Transaction tx2 = session.beginTransaction();

        String hql = "update Service set name=:n, status=:st where id=:id";

        Query q = session.createQuery(hql);

        q.setParameter("n", "Mobile Repair");
        q.setParameter("st", "Completed");
        q.setParameter("id", 1);

        int rows = q.executeUpdate();

        System.out.println(rows + " Record Updated");

        tx2.commit();

        session.close();
        sf.close();
    }
}