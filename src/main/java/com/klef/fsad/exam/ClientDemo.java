
package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.klef.fsad.exam.entity.Movie;
import com.klef.fsad.exam.util.HibernateUtil;

public class ClientDemo {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        Movie m = new Movie();
        m.setName("RRR");
        m.setDate("2024-01-10");
        m.setStatus("Released");

        session.save(m);

        System.out.println("Movie Inserted");

        tx.commit();

        session.beginTransaction();

        String hql = "update Movie set name=?1, status=?2 where id=?3";

        Query q = session.createQuery(hql);
        q.setParameter(1, "RRR Updated");
        q.setParameter(2, "Blockbuster");
        q.setParameter(3, 1);

        int result = q.executeUpdate();

        System.out.println("Records Updated = " + result);

        session.getTransaction().commit();
        session.close();
    }
}
