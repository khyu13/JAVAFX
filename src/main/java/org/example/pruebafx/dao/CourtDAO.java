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

    public void deleteWithDependencies(Court court) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            // 1. Eliminar reservas de esa pista
            session.createMutationQuery(
                            "DELETE FROM Reservation r WHERE r.court.id = :courtId")
                    .setParameter("courtId", court.getId())
                    .executeUpdate();

            // 2. Eliminar de favoritos (SQL nativo)
            session.createNativeQuery(
                            "DELETE FROM user_favorites WHERE court_id = :courtId")
                    .setParameter("courtId", court.getId())
                    .executeUpdate();

            // 3. Eliminar la pista
            Court managed = session.get(Court.class, court.getId());
            if (managed != null) {
                session.remove(managed);
            }

            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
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

    public List<String> findAllSportNames() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT DISTINCT c.sport.name FROM Court c ORDER BY c.sport.name", String.class)
                    .list();
        }
    }

}