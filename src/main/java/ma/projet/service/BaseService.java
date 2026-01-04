package ma.projet.service;

import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;
import java.util.function.Consumer;

public abstract class BaseService<T> implements IDao<T> {
    private final Class<T> clazz;

    protected BaseService(Class<T> clazz) {
        this.clazz = clazz;
    }

    @Override
    public boolean create(T o) {
        return withTransaction(session -> session.persist(o));
    }

    @Override
    public boolean update(T o) {
        return withTransaction(session -> {
            session.merge(o);
        });
    }

    @Override
    public boolean delete(T o) {
        return withTransaction(session -> session.remove(session.contains(o) ? o : session.merge(o)));
    }

    @Override
    public T findById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(clazz, id);
        }
    }

    @Override
    public List<T> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from " + clazz.getSimpleName(), clazz).getResultList();
        }
    }

    private boolean withTransaction(Consumer<Session> work) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            work.accept(session);
            tx.commit();
            return true;
        } catch (Exception ex) {
            if (tx != null) tx.rollback();
            ex.printStackTrace();
            return false;
        }
    }
}
