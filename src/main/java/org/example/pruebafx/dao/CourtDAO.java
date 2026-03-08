package org.example.pruebafx.dao;

import org.example.pruebafx.model.Court;
import org.example.pruebafx.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class CourtDAO {

    public void save(Court court) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            session.persist(court);

            tx.commit();

        } catch (Exception e) {

            if (tx != null) tx.rollback();

            throw e;
        }
    }

    public void update(Court court) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            session.merge(court);

            tx.commit();

        } catch (Exception e) {

            if (tx != null) tx.rollback();

            throw e;
        }
    }

    public void delete(Court court) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            session.remove(session.merge(court));

            tx.commit();

        } catch (Exception e) {

            if (tx != null) tx.rollback();

            throw e;
        }
    }

    public List<Court> findAll() {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                    "FROM Court",
                    Court.class
            ).list();
        }
    }

    public Court findByName(String name) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                            "FROM Court c WHERE c.name = :name",
                            Court.class
                    ).setParameter("name", name)
                    .uniqueResult();
        }
    }
}