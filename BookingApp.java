import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BookingApp {
    private static final String EVENT_NAME = "Globe Summer Festival";
    private static final String EVENT_DATE = "April 27, 2027";
    private static final String EVENT_TIME = "8:00 PM";

    private final Seat[] seats;
    private final Scanner input = new Scanner(System.in);

    public BookingApp() {
        seats = new Seat[] {
            new RegularSeat("R1"), new RegularSeat("R2"), new RegularSeat("R3"),
            new RegularSeat("R4"), new RegularSeat("R5"), new RegularSeat("R6"), new RegularSeat("R7"), new RegularSeat("R8"), 
            new RegularSeat("R9"), new RegularSeat("R10"),
            new VipSeat("V1"), new VipSeat("V2"), new VipSeat("V3"),
            new VipSeat("V4"), new VipSeat("V5")
        };
    }

    public static void main(String[] args) {
        new BookingApp().run();
    }

    public void run() {
        System.out.println("<<< " + EVENT_NAME + " >>>");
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

        System.out.println("Thank You");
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
            System.out.print("Seat number (or F to finish): ");
            String code = input.nextLine().trim();

            if (code.equals("F")) {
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

        if (!confirmYesNo("Confirm booking of " + chosen.size() + " seat(s)? (YES/NO): ")) {
            System.out.println("Booking cancelled. Nothing was changed.");
            return;
        }

        for (Seat seat : chosen) {
            Bookable item = seat;   // called through a Bookable reference
            item.book();
        }

        printTicket(chosen, total);
    }

    // Keeps asking until the user types YES or NO. Returns true for YES.
    private boolean confirmYesNo(String prompt) {
        while (true) {
            System.out.print(prompt);
            String answer = input.nextLine().trim().toUpperCase();

            if (answer.equals("YES")) {
                return true;
            } else if (answer.equals("NO")) {
                return false;
            }
            System.out.println("Please type YES or NO.");
        }
    }

    private void printTicket(List<Seat> chosen, double total) {
        System.out.println("\n========== TICKET ==========");
        System.out.println("Event: " + EVENT_NAME);
        System.out.println("Date:  " + EVENT_DATE);
        System.out.println("Time:  " + EVENT_TIME);
        System.out.println("----------------------------");
        for (Seat seat : chosen) {
            System.out.printf("Seat %-4s %-8s PHP %,10.2f%n",
                    seat.getNumber(), seat.getType(), seat.getPrice());
        }
        System.out.println("----------------------------");
        System.out.printf("TOTAL: PHP %,.2f%n", total);
        System.out.println("============================");
    }
}