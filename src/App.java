import model.Room;
import model.Customer;
import model.Reservation;
import service.Hotel;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class App {
    private static Hotel hotel = new Hotel();
    private static Scanner scanner = new Scanner(System.in);
    private static DateTimeFormatter df = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static void main(String[] args) {
        System.out.println("=== Hotel Reservation System ===");
        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1": addRoom(); break;
                case "2": listRooms(); break;
                case "3": viewAvailableRooms(); break;
                case "4": bookRoom(); break;
                case "5": cancelReservation(); break;
                case "6": viewReservations(); break;
                case "0": running = false; break;
                default: System.out.println("Invalid choice. Try again.");
            }
        }
        System.out.println("Goodbye!");
    }

    private static void printMenu() {
        System.out.println("\nMenu:");
        System.out.println("1. Add Room");
        System.out.println("2. List All Rooms");
        System.out.println("3. List Available Rooms");
        System.out.println("4. Book Room");
        System.out.println("5. Cancel Reservation");
        System.out.println("6. View Reservations");
        System.out.println("0. Exit");
        System.out.print("Enter choice: ");
    }

    private static void addRoom() {
        try {
            System.out.print("Room number (int): ");
            int num = Integer.parseInt(scanner.nextLine());
            System.out.print("Type (Single/Double/Suite): ");
            String type = scanner.nextLine();
            System.out.print("Price per night: ");
            double price = Double.parseDouble(scanner.nextLine());
            Room r = new Room(num, type, price);
            hotel.addRoom(r);
            System.out.println("Room added.");
        } catch (Exception e) {
            System.out.println("Invalid input. Aborted.");
        }
    }

    private static void listRooms() {
        List<Room> all = hotel.listAllRooms();
        if (all.isEmpty()) {
            System.out.println("No rooms configured.");
            return;
        }
        all.forEach(System.out::println);
    }

    private static void viewAvailableRooms() {
        List<Room> available = hotel.listAvailableRooms();
        if (available.isEmpty()) {
            System.out.println("No available rooms.");
            return;
        }
        available.forEach(System.out::println);
    }

    private static void bookRoom() {
        try {
            System.out.print("Enter room number to book: ");
            int num = Integer.parseInt(scanner.nextLine());
            Optional<Room> maybe = hotel.findRoomByNumber(num);
            if (!maybe.isPresent()) {
                System.out.println("Room not found.");
                return;
            }
            if (!maybe.get().isAvailable()) {
                System.out.println("Room is not available.");
                return;
            }
            System.out.print("Customer name: ");
            String name = scanner.nextLine();
            System.out.print("Phone: ");
            String phone = scanner.nextLine();
            System.out.print("Email: ");
            String email = scanner.nextLine();
            System.out.print("Check-in date (yyyy-MM-dd): ");
            LocalDate in = LocalDate.parse(scanner.nextLine(), df);
            System.out.print("Check-out date (yyyy-MM-dd): ");
            LocalDate out = LocalDate.parse(scanner.nextLine(), df);

            Customer c = new Customer(name, phone, email);
            Optional<Reservation> res = hotel.bookRoom(num, c, in, out);
            if (res.isPresent()) {
                System.out.println("Booking successful! Reservation id: " + res.get().getReservationId());
                System.out.println(res.get());
            } else {
                System.out.println("Booking failed.");
            }
        } catch (Exception e) {
            System.out.println("Error during booking: " + e.getMessage());
        }
    }

    private static void cancelReservation() {
        System.out.print("Enter reservation ID to cancel: ");
        String id = scanner.nextLine();
        boolean ok = hotel.cancelReservation(id);
        if (ok) System.out.println("Reservation cancelled.");
        else System.out.println("Reservation not found.");
    }

    private static void viewReservations() {
        List<Reservation> res = hotel.listReservations();
        if (res.isEmpty()) {
            System.out.println("No reservations.");
            return;
        }
        res.forEach(System.out::println);
    }
}
