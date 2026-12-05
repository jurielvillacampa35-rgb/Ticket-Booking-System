public class RegularSeat extends Seat {
    private static final double PRICE = 1000.00;

    public RegularSeat(String number) {
        super(number, "Regular");
    }

    @Override
    public double getPrice() {
        return PRICE;
    }
}