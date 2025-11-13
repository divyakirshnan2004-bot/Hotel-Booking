package hotelbooking.service;

import java.util.List;

import hotelbooking.model.Hotel;

public interface HotelService {
    Hotel addHotel(Hotel hotel);
    List<Hotel> listHotels();
}
