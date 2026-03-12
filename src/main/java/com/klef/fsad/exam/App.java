package com.klef.fsad.exam;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
/**
 * Hello world!
 */
import com.klef.fsad.exam.Shipment;
public class App {
    public static void main(String[] args) {
    	Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // I. Insert Record using Persistent Object
        Shipment s = new Shipment(
                "Electronics",
                "2026-03-12",
                "Shipped",
                "Hyderabad",
                25.5
        );

        session.save(s);
        System.out.println("Shipment Inserted Successfully");

        tx.commit();

        // II. Delete using HQL Named Parameter
        session.beginTransaction();

        int deleteId = 1;

        Query q = session.createQuery("delete from Shipment where id = :sid");
        q.setParameter("sid", deleteId);

        int result = q.executeUpdate();

        System.out.println(result + " record deleted");

        session.getTransaction().commit();

        session.close();
        sf.close();
    }
}
