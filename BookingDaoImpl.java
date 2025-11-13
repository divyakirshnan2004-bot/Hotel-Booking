package hotelbooking.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import hotelbooking.model.Booking;
import hotelbooking.util.HibernateUtil;

public class BookingDaoImpl implements BookingDao {
    @Override
    public Booking save(Booking booking) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(booking);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
        return booking;
    }
}