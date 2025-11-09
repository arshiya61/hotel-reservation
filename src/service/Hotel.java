package service;

import model.Room;
import model.Customer;
import model.Reservation;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Hotel {
    private List<Room> rooms;
    private List<Reservation> reservations;

    private static final String ROOM_FILE = "data/rooms.dat";
    private static final String RES_FILE = "data/reservations.dat";

    public Hotel() {
        rooms = new ArrayList<>();
        reservations = new ArrayList<>();
        load();
    }

    // Room management
    public void addRoom(Room room) {
        rooms.add(room);
        saveRooms();
    }

    public List<Room> listAllRooms() {
        return new ArrayList<>(rooms);
    }

    public List<Room> listAvailableRooms() {
        return rooms.stream().filter(Room::isAvailable).collect(Collectors.toList());
    }

    public Optional<Room> findRoomByNumber(int roomNumber) {
        return rooms.stream().filter(r -> r.getRoomNumber() == roomNumber).findFirst();
    }

    // Booking
    public Optional<Reservation> bookRoom(int roomNumber, Customer customer, LocalDate checkIn, LocalDate checkOut) {
        Optional<Room> maybeRoom = findRoomByNumber(roomNumber);
        if (!maybeRoom.isPresent()) return Optional.empty();
        Room room = maybeRoom.get();
        if (!room.isAvailable()) return Optional.empty();

        Reservation res = new Reservation(room, customer, checkIn, checkOut);
        reservations.add(res);
        room.setAvailable(false);
        saveAll();
        return Optional.of(res);
    }

    public boolean cancelReservation(String reservationId) {
        Optional<Reservation> maybe = reservations.stream()
                .filter(r -> r.getReservationId().equals(reservationId))
                .findFirst();
        if (!maybe.isPresent()) return false;
        Reservation r = maybe.get();
        r.getRoom().setAvailable(true);
        reservations.remove(r);
        saveAll();
        return true;
    }

    public List<Reservation> listReservations() {
        return new ArrayList<>(reservations);
    }

    // Persistence
    @SuppressWarnings("unchecked")
    private void load() {
        // create data folder if not exists
        File dir = new File("data");
        if (!dir.exists()) dir.mkdir();

        // rooms
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ROOM_FILE))) {
            rooms = (List<Room>) ois.readObject();
        } catch (Exception e) {
            // no rooms saved yet or error: initialize empty
            rooms = new ArrayList<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(RES_FILE))) {
            reservations = (List<Reservation>) ois.readObject();
        } catch (Exception e) {
            reservations = new ArrayList<>();
        }
    }

    private void saveRooms() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ROOM_FILE))) {
            oos.writeObject(rooms);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void saveReservations() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(RES_FILE))) {
            oos.writeObject(reservations);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void saveAll() {
        saveRooms();
        saveReservations();
    }
}
