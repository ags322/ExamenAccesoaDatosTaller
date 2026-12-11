package org.example.config;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class SessionFactoryProvider {

    private static final SessionFactory factory;

    static {

        factory =
                new Configuration()
                        .configure()
                        .buildSessionFactory();
    }

    public static SessionFactory getFactory() {
        return factory;
    }
}