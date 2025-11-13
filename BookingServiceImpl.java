package hotelbooking.service;

import java.time.LocalDate;
import java.util.List;

import hotelbooking.dao.BookingDao;
import hotelbooking.dao.BookingDaoImpl;
import hotelbooking.dao.RoomDao;
import hotelbooking.dao.RoomDaoImpl;
import hotelbooking.dao.UserDao;
import hotelbooking.dao.UserDaoImpl;
import hotelbooking.model.Booking;
import hotelbooking.model.Room;

public class BookingServiceImpl implements BookingService {
    private BookingDao bookingDao = new BookingDaoImpl();
    private RoomDao roomDao = new RoomDaoImpl();
    private UserDao userDao = new UserDaoImpl();

    @Override
    public Booking bookRoom(Long userId, Long roomId, LocalDate start, LocalDate end) throws Exception {
        List<Room> available = roomDao.findAvailable(userDao.findById(userId).getId(), start, end);
        Room room = roomDao.findAvailable(roomId, start, end).stream().findFirst().orElse(null);
        if (room == null) throw new Exception("Room not available!");

        Booking booking = new Booking();
        booking.setUser(userDao.findById(userId));
        booking.setRoom(room);
        booking.setStartDate(start);
        booking.setEndDate(end);

        return bookingDao.save(booking);
    }
}