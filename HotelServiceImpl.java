package hotelbooking.service;

import java.util.List;

import hotelbooking.dao.HotelDao;
import hotelbooking.dao.HotelDaoImpl;
import hotelbooking.model.Hotel;

public class HotelServiceImpl implements HotelService {
    private HotelDao dao = new HotelDaoImpl();

    @Override
    public Hotel addHotel(Hotel hotel) {
        return dao.save(hotel);
    }

    @Override
    public List<Hotel> listHotels() {
        return dao.findAll();
    }
}
