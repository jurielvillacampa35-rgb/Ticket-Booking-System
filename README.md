# Ticket-Booking-System

Juriel David Villacampa
Heart Davy Galabo
BSIT 2-A

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BookingApp {
    private static final String EVENT_NAME = "Summer Concert Night";
    private static final String EVENT_DATE = "December 20, 2026";
    private static final String EVENT_TIME = "7:00 PM";

    private final Seat[] seats;
    private final Scanner input = new Scanner(System.in);

    public BookingApp() {
        seats = new Seat[] {
            new RegularSeat("A1"), new RegularSeat("A2"), new RegularSeat("A3"),
            new RegularSeat("A4"), new RegularSeat("A5"),
            new VipSeat("V1"), new VipSeat("V2"), new VipSeat("V3"),
            new VipSeat("V4"), new VipSeat("V5")
        };
    }

    public static void main(String[] args) {
        new BookingApp().run();
    }

    public void run() {
        System.out.println("=== " + EVENT_NAME + " ===");
        System.out.println(EVENT_DATE + " at " + EVENT_TIME);

        boolean running = true;
        while (running) {
            System.out.println("\n[V] View seats  [B] Book seats  [E] Exit");
            System.out.print("Choose: ");
            String choice = input.nextLine().trim().toUpperCase();

            switch (choice) {
                case "V" -> viewSeats();
                case "B" -> bookSeats();
                case "E" -> running = false;
                default -> System.out.println("Invalid choice. Enter V, B or E.");
            }
        }

        System.out.println("Goodbye!");
        input.close();
    }

    private void viewSeats() {
        System.out.println("\nSeat  Type     Price        Status");
        System.out.println("----  -------  -----------  ------");
        for (Seat seat : seats) {
            System.out.printf("%-5s %-8s PHP %,8.2f  %s%n",
                    seat.getNumber(), seat.getType(), seat.getPrice(), seat.getStatus());
        }
    }

    private Seat findSeat(String number) {
        for (Seat seat : seats) {
            if (seat.getNumber().equalsIgnoreCase(number)) {
                return seat;
            }
        }
        return null;
    }

    private void bookSeats() {
        List<Seat> chosen = new ArrayList<>();
        System.out.println("Enter seat numbers one at a time. Enter 0 to finish.");

        while (true) {
            System.out.print("Seat number (or 0 to finish): ");
            String code = input.nextLine().trim();

            if (code.equals("0")) {
                break;
            }

            Seat seat = findSeat(code);
            if (seat == null) {
                System.out.println("Seat " + code + " does not exist.");
            } else if (seat.isBooked()) {
                System.out.println("Seat " + code + " is already booked.");
            } else if (chosen.contains(seat)) {
                System.out.println("Seat " + code + " is already in this booking.");
            } else {
                chosen.add(seat);
                System.out.println("Added seat " + seat.getNumber() + ".");
            }
        }

        if (chosen.isEmpty()) {
            System.out.println("No seats chosen. Nothing was booked.");
            return;
        }

        double total = 0;
        for (Seat seat : chosen) {
            total += seat.getPrice();
        }

public abstract class Seat implements Bookable {
    private final String number;
    private final String type;
    private boolean booked;

    public Seat(String number, String type) {
        this.number = number;
        this.type = type;
        this.booked = false;
    }

    public String getNumber() {
        return number;
    }

    public String getType() {
        return type;
    }

    public boolean isBooked() {
        return booked;
    }

    public String getStatus() {
        return booked ? "Booked" : "Open";
    }

    @Override
    public void book() {
        booked = true;
    }

    @Override
    public void cancel() {
        booked = false;
    }

    // Each subclass prices itself
    public abstract double getPrice();
}
