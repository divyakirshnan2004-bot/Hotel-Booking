package hotelbooking.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import hotelbooking.model.User;
import hotelbooking.util.HibernateUtil;

public class UserDaoImpl implements UserDao {
    @Override
    public User save(User user) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(user);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
        return user;
    }

    @Override
    public User findByEmail(String email) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from User where email=:email", User.class)
                          .setParameter("email", email)
                          .uniqueResult();
        }
    }

    @Override
    public User findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(User.class, id);
        }
    }
}