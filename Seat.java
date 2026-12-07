public abstract class Seat implements Bookable {

   
    private final String seatNumber;
    private final double basePrice;
    private boolean booked;              

    public Seat(String seatNumber, double basePrice) {   
        this.seatNumber = seatNumber;
        this.basePrice = basePrice;
        this.booked = false;
    }

    
    public String getSeatNumber() { return seatNumber; }
    public double getBasePrice()  { return basePrice; }
    public boolean isBooked()     { return booked; }

    
    public abstract double getPrice();
    public abstract String getSeatType();

    
    @Override
    public boolean book() {
        if (booked) {
            return false;          
        }
        booked = true;
        return true;
    }

    @Override
    public boolean cancel() {
        if (!booked) {
            return false;         
        }
        booked = false;
        return true;
    }

   
    public void displayInfo() {
        System.out.printf("%-5s %-9s PHP %8.2f   %s%n",
                seatNumber,
                getSeatType(),          
                getPrice(),             
                booked ? "Booked" : "Open");
    }
}