package hotelbooking.model;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="rooms")
public class Room {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String number;
    private String type;
    private BigDecimal pricePerNight;

    @ManyToOne
    @JoinColumn(name="hotel_id")
    private Hotel hotel;

    @OneToMany(mappedBy="room", cascade=CascadeType.ALL)
    private Set<Booking> bookings = new HashSet<>();

    // Getters & Setters
    public Long getId() { 
    	return id; 
    	}
    public void setId(Long id) { 
    	this.id = id; 
    	}
    public String getNumber() { 
    	return number;
    	}
    public void setNumber(String number) {
    	this.number = number; 
    	}
    public String getType() {
    	return type; 
    	}
    public void setType(String type) { 
    	this.type = type;
    	}
    public BigDecimal getPricePerNight() { 
    	return pricePerNight; 
    	}
    public void setPricePerNight(BigDecimal pricePerNight) { 
    	this.pricePerNight = pricePerNight; 
    	}
    public Hotel getHotel() { 
    	return hotel;
    	}
    public void setHotel(Hotel hotel) { 
    	this.hotel = hotel; 
    	}
}
