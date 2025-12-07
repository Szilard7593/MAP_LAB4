package Repository;

import Entitati.Entitate;
import Exceptii.IdDuplicatExceptie;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.List;

public class HibernateRepo<T extends Entitate> extends Repo<T> {
    private static SessionFactory sessionFactory;
    private final Class<T> tip;

    public HibernateRepo(Class<T> tip) {
        this.tip = tip;
        if (this.sessionFactory == null) {
            try{
                sessionFactory = new Configuration().configure().buildSessionFactory();
            }
            catch (Exception e){
                e.printStackTrace();
            }
        }
    }
    @Override
    public void addElement(T element) throws IdDuplicatExceptie {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            if (session.get(tip, element.getID()) != null) {
                throw new IdDuplicatExceptie("Elementul cu ID " + element.getID() + " exista deja.");
            }
            session.persist(element);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    @Override
    public void deleteElementById(int id) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            T element = session.get(tip, id);
            if (element != null) {
                session.remove(element);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    @Override
    public void updateElement(T element) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            session.merge(element);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    @Override
    public T findById(int id) {
        try (Session session = sessionFactory.openSession()) {
            return session.get(tip, id);
        }
    }

    @Override
    public ArrayList<T> getAll() {
        try (Session session = sessionFactory.openSession()) {
            List<T> result = session.createQuery("from " + tip.getSimpleName(), tip).list();
            return new ArrayList<>(result);
        }
    }

    @Override
    public int size() {
        try (Session session = sessionFactory.openSession()) {
            Long count = session.createQuery("select count(*) from " + tip.getSimpleName(), Long.class).uniqueResult();
            return count.intValue();
        }
    }
}

