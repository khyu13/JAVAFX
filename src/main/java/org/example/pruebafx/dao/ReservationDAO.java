package org.example.pruebafx.dao;

import org.example.pruebafx.model.Reservation;
import org.example.pruebafx.model.User;
import org.example.pruebafx.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class ReservationDAO {

    public void save(Reservation reservation) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            session.persist(reservation);

            tx.commit();

        } catch (Exception e) {

            if (tx != null) tx.rollback();

            throw e;
        }
    }

    public void update(Reservation reservation) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            session.merge(reservation);

            tx.commit();

        } catch (Exception e) {

            if (tx != null) tx.rollback();

            throw e;
        }
    }

    public void delete(Reservation reservation) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            session.remove(session.merge(reservation));

            tx.commit();

        } catch (Exception e) {

            if (tx != null) tx.rollback();

            throw e;
        }
    }

    public List<Reservation> findByUser(User user) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                    "FROM Reservation r WHERE r.user = :user",
                    Reservation.class
            ).setParameter("user", user).list();
        }
    }
}