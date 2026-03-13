package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        // Open Session
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // Insert Record
        Delivery d = new Delivery(1,"Amazon","2026-03-13","Delivered");
        session.save(d);

        tx.commit();
        System.out.println("Record Inserted");

        // Open new session
        session = HibernateUtil.getSessionFactory().openSession();
        tx = session.beginTransaction();

        // HQL Delete using positional parameter
        Query<?> q = session.createQuery("delete from Delivery where id=?1");
        q.setParameter(1,1);

        int result = q.executeUpdate();

        tx.commit();
        session.close();

        System.out.println("Deleted Rows: " + result);
    }
}