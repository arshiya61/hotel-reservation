package model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

public class Reservation implements Serializable {
    private static final long serialVersionUID = 1L;
    private String reservationId;
    private Room room;
    private Customer customer;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private double totalPrice;

    public Reservation(Room room, Customer customer, LocalDate checkIn, LocalDate checkOut) {
        this.reservationId = UUID.randomUUID().toString().substring(0, 8);
        this.room = room;
        this.customer = customer;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        long nights = ChronoUnit.DAYS.between(checkIn, checkOut);
        if (nights <= 0) nights = 1;
        this.totalPrice = nights * room.getPricePerNight();
    }

    public String getReservationId() { return reservationId; }
    public Room getRoom() { return room; }
    public Customer getCustomer() { return customer; }
    public LocalDate getCheckIn() { return checkIn; }
    public LocalDate getCheckOut() { return checkOut; }
    public double getTotalPrice() { return totalPrice; }

    @Override
    public String toString() {
        return "Reservation{" +
                "id='" + reservationId + '\'' +
                ", room=" + room.getRoomNumber() +
                ", type=" + room.getType() +
                ", customer=" + customer +
                ", checkIn=" + checkIn +
                ", checkOut=" + checkOut +
                ", total=" + totalPrice +
                '}';
    }
}
