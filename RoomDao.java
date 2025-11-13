package hotelbooking.dao;

import java.time.LocalDate;
import java.util.List;

import hotelbooking.model.Room;

public interface RoomDao {
    Room save(Room room);
    List<Room> findAvailable(Long hotelId, LocalDate start, LocalDate end);
}