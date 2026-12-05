public class VipSeat extends Seat {
    private static final double PRICE = 3000.00;

    public VipSeat(String number) {
        super(number, "VIP");
    }

    @Override
    public double getPrice() {
        return PRICE;
    }
}