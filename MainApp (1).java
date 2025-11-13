package hotelbooking.app;

import java.math.BigDecimal;
import java.time.LocalDate;

import hotelbooking.model.Booking;
import hotelbooking.model.Hotel;
import hotelbooking.model.Room;
import hotelbooking.model.User;
import hotelbooking.service.BookingService;
import hotelbooking.service.BookingServiceImpl;
import hotelbooking.service.HotelService;
import hotelbooking.service.HotelServiceImpl;
import hotelbooking.service.RoomService;
import hotelbooking.service.RoomServiceImpl;
import hotelbooking.service.UserService;
import hotelbooking.service.UserServiceImpl;

public class MainApp {
	public static void main(String[] args) throws Exception {
        UserService userService = new UserServiceImpl();
        HotelService hotelService = new HotelServiceImpl();
        RoomService roomService = new RoomServiceImpl();
        BookingService bookingService = new BookingServiceImpl();

        // Register user
        User user = new User();
        user.setEmail("john@example.com");
        user.setName("John");
        user.setPassword("12345");
        userService.register(user);

        // Add hotel
        Hotel h = new Hotel();
        h.setName("Ocean View");
        h.setAddress("Miami Beach");
        hotelService.addHotel(h);

        // Add room
        Room r = new Room();
        r.setHotel(h);
        r.setNumber("101");
        r.setType("Deluxe");
        r.setPricePerNight(new BigDecimal("200"));
        roomService.addRoom(r);

        // Book room
        Booking booking = bookingService.bookRoom(user.getId(), r.getId(),
                LocalDate.now().plusDays(1), LocalDate.now().plusDays(3));

        System.out.println("Booking created for " + booking.getUser().getName());
    }

}
