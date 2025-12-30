package com.carrental.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.carrental.entity.*;

public class HibernateUtil {

    private static SessionFactory sessionFactory;

    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            sessionFactory = new Configuration()
                    .configure("hibernate.cfg.xml")
                    .addAnnotatedClass(Car.class)
                    .addAnnotatedClass(User.class)
                    .addAnnotatedClass(Booking.class)
                    .addAnnotatedClass(Payment.class)
                    .buildSessionFactory();
        }
        return sessionFactory;
    }
}