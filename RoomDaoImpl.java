package hotelbooking.dao;

import java.time.LocalDate;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import hotelbooking.model.Room;
import hotelbooking.util.HibernateUtil;

public class RoomDaoImpl implements RoomDao {
    @Override
    public Room save(Room room) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(room);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
        return room;
    }

    @Override
    public List<Room> findAvailable(Long hotelId, LocalDate start, LocalDate end) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "select r from Room r where r.hotel.id = :hotelId and " +
                    "r.id not in (select b.room.id from Booking b where (:start <= b.endDate and :end >= b.startDate))";
            return session.createQuery(hql, Room.class)
                    .setParameter("hotelId", hotelId)
                    .setParameter("start", start)
                    .setParameter("end", end)
                    .list();
        }
    }
}
