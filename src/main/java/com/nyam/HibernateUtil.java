package com.nyam;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
    private static final SessionFactory factory = buildSessionFactory();

    private HibernateUtil(){}


    private static SessionFactory buildSessionFactory() {
        String dbPassword = System.getenv("DB_PASSWORD");
        if(dbPassword == null || dbPassword.isBlank()){
            throw new IllegalStateException("DB_PASSWORD environment variable is not set!");
        }
        try {
            return new Configuration()
                    .configure()
                    .setProperty("hibernate.connection.password", dbPassword)
                    .addAnnotatedClass(Expenses.class)
                    .buildSessionFactory();
        } catch (Throwable ex) {
            System.err.println("SessionFactory creation failed: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }
    public static SessionFactory getSessionFactory(){
        return factory;
    }
    public static void shutdown() {
        if (factory != null && !factory.isClosed()) {
            factory.close();
        }
    }
}
