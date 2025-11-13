package hotelbooking.dao;

import hotelbooking.model.Booking;

public interface BookingDao {
    Booking save(Booking booking);
}