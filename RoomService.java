package hotelbooking.service;

import java.time.LocalDate;
import java.util.List;

import hotelbooking.model.Room;

public interface RoomService {
    Room addRoom(Room room);
    List<Room> availableRooms(Long hotelId, LocalDate start, LocalDate end);
}