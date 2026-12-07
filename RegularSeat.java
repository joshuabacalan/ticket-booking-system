public class RegularSeat extends Seat {

    public RegularSeat(String seatNumber, double basePrice) {
        super(seatNumber, basePrice);
    }

    @Override
    public double getPrice() {
        return getBasePrice();         
    }

    @Override
    public String getSeatType() {
        return "Regular";
    }
}