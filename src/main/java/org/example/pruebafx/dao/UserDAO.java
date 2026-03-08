package org.example.pruebafx.dao;

import org.example.pruebafx.model.User;
import org.example.pruebafx.model.Court;
import org.example.pruebafx.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class UserDAO {

    public void save(User user) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            session.persist(user);

            tx.commit();

        } catch (Exception e) {

            if (tx != null) tx.rollback();

            throw e;
        }
    }

    public User findByEmail(String email) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                            "FROM User u WHERE u.email = :email",
                            User.class
                    ).setParameter("email", email)
                    .uniqueResult();
        }
    }

    public void addFavorite(User user, Court court) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            user = session.merge(user);

            user.getFavoriteCourts().add(court);

            tx.commit();
        }
    }

    public void removeFavorite(User user, Court court) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            user = session.merge(user);

            user.getFavoriteCourts().remove(court);

            tx.commit();
        }
    }

    public List<Court> getFavorites(User user) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            user = session.merge(user);

            return user.getFavoriteCourts();
        }
    }

    public void update(User user) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.merge(user);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public List<User> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM User", User.class).list();
        }
    }
}