public class VipSeat extends Seat {

    private static final double VIP_PREMIUM = 250.00;   

    public VipSeat(String seatNumber, double basePrice) {
        super(seatNumber, basePrice);
    }

    @Override
    public double getPrice() {
        return getBasePrice() + VIP_PREMIUM;  
    }

    @Override
    public String getSeatType() {
        return "VIP";
    }
}