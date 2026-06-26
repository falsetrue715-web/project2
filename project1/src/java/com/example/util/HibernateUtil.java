package com.example.util;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.service.ServiceRegistry;

public class HibernateUtil {

    private static SessionFactory sessionFactory;
    

    // Static block to initialize the SessionFactory
    static {
        try {
            // Load the Hibernate configuration file
            Configuration configuration = new Configuration();
            configuration.configure("hibernate.cfg.xml");

            // Create ServiceRegistry from configuration
            ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder()
                    .applySettings(configuration.getProperties()).build();

            // Build the SessionFactory
            sessionFactory = configuration.buildSessionFactory(serviceRegistry);
        } catch (Throwable ex) {
            // Log the exception
            System.err.println("Initial SessionFactory creation failed." + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            try {
                sessionFactory = new Configuration().configure().buildSessionFactory();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return sessionFactory;
    }

    // Add this method to set a mock SessionFactory for testing purposes
    public static void setSessionFactory(SessionFactory sessionFactoryMock) {
        sessionFactory = sessionFactoryMock;
    }

    public static void shutdown() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
    }
    
    public interface SessionFactoryProvider {
    Session openSession();
}

public class HibernateSessionFactory implements SessionFactoryProvider {
    @Override
    public Session openSession() {
        return HibernateUtil.getSessionFactory().openSession();
    }
}

}



