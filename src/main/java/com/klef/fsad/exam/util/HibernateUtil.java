
package com.klef.fsad.exam.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import com.klef.fsad.exam.entity.Movie;

public class HibernateUtil {

    private static final SessionFactory sessionFactory;

    static {
        try {
            sessionFactory = new Configuration()
                    .configure()
                    .addAnnotatedClass(Movie.class)
                    .buildSessionFactory();
        } catch (Throwable ex) {
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}
