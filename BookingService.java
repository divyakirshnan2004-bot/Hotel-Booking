package hotelbooking.service;

import java.time.LocalDate;

import hotelbooking.model.Booking;

public interface BookingService {
    Booking bookRoom(Long userId, Long roomId, LocalDate start, LocalDate end) throws Exception;
}
