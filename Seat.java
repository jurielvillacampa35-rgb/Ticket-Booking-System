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