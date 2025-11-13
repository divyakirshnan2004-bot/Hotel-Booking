package hotelbooking.service;

import java.time.LocalDate;
import java.util.List;

import hotelbooking.dao.RoomDao;
import hotelbooking.dao.RoomDaoImpl;
import hotelbooking.model.Room;

public class RoomServiceImpl implements RoomService {
    private RoomDao dao = new RoomDaoImpl();

    @Override
    public Room addRoom(Room room) {
        return dao.save(room);
    }

    @Override
    public List<Room> availableRooms(Long hotelId, LocalDate start, LocalDate end) {
        return dao.findAvailable(hotelId, start, end);
    }
}
