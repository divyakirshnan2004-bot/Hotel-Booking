package hotelbooking.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import hotelbooking.model.Hotel;
import hotelbooking.util.HibernateUtil;

public class HotelDaoImpl implements HotelDao {
    @Override
    public Hotel save(Hotel hotel) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(hotel);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
        return hotel;
    }

    @Override
    public Hotel findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Hotel.class, id);
        }
    }

    @Override
    public List<Hotel> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Hotel", Hotel.class).list();
        }
    }
}