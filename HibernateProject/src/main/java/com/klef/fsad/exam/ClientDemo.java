package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Course c = new Course(
                "fsad",
                "fsad technologies",
                LocalDate.of(2026, 6, 1),
                "Active"
        );

        session.persist(c);

        tx.commit();
        session.close();

        int id = c.getId();

        System.out.println("Record inserted with ID: " + id);

        Session session2 = factory.openSession();

        Course course = session2.get(Course.class, id);

        if (course != null) {
            System.out.println("Course Details:");
            System.out.println(course);
        }

        session2.close();
        factory.close();
    }
}