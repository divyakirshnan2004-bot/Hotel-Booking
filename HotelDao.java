package hotelbooking.dao;

import java.util.List;

import hotelbooking.model.Hotel;

public interface HotelDao {
    Hotel save(Hotel hotel);
    Hotel findById(Long id);
    List<Hotel> findAll();
}
