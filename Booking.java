package hotelbooking.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="bookings")
public class Booking {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne @JoinColumn(name="user_id")
    private User user;

    @ManyToOne @JoinColumn(name="room_id")
    private Room room;

    private LocalDate startDate;
    private LocalDate endDate;

    // Getters & Setters
    public Long getId() {
    	return id; 
    	}
    public void setId(Long id) { 
    	this.id = id; 
    	}
    public User getUser() { 
    	return user;
    	}
    public void setUser(User user) {
    	this.user = user; 
    	}
    public Room getRoom() { 
    	return room; 
    	}
    public void setRoom(Room room) { 
    	this.room = room; 
    	}
    public LocalDate getStartDate() { 
    	return startDate; 
    	}
    public void setStartDate(LocalDate startDate) {
    	this.startDate = startDate;
    	}
    public LocalDate getEndDate() { 
    	return endDate; 
    	}
    public void setEndDate(LocalDate endDate) {
    	this.endDate = endDate; 
    	}
}
