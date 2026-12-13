import java.util.Scanner;

public class BookingApp {

    private static final String EVENT_NAME = "Campus  Night: The CCS NIGHT Story";
    private static final String EVENT_DATE = "December 12, 2026";
    private static final String EVENT_TIME = "7:00 PM";
 
    private static Seat[] seats = new Seat[10];
    private static int seatCount = 0;

    private static Scanner sc = new Scanner(System.in);
   
    public static void main(String[] args) {
        loadSampleSeats();          

        int choice;
        do {                        
            printMenu();
            choice = readInt("Choose: ");

            switch (choice) {
                case 1:
                    viewSeats();
                    break;
                case 2:
                    bookSeats();
                    break;
                case 3:
                    cancelBooking();     
                    break;
                case 0:
                    System.out.println("\nThank you for using the Ticket Booking System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid menu choice. Please enter 0, 1, 2 or 3.");
            }
        } while (choice != 0);
    }

    
    private static void loadSampleSeats() {
        addSeat(new RegularSeat("A1", 250.00));
        addSeat(new RegularSeat("A2", 250.00));
        addSeat(new RegularSeat("A3", 250.00));
        addSeat(new RegularSeat("A4", 250.00));
        addSeat(new VipSeat("B1", 500.00));
        addSeat(new VipSeat("B2", 500.00));

       
        seats[5].book();
    }

    private static void addSeat(Seat s) {
        if (seatCount < seats.length) {
            seats[seatCount] = s;
            seatCount++;
        }
    }

    
    private static void printMenu() {
        System.out.println("\n===== TICKET BOOKING SYSTEM =====");
        System.out.println("[1] View seats");
        System.out.println("[2] Book seats");
        System.out.println("[3] Cancel a booking");
        System.out.println("[0] Exit");
    }

   
    private static void viewSeats() {
        System.out.println("\nEvent : " + EVENT_NAME);
        System.out.println("Date  : " + EVENT_DATE + "  " + EVENT_TIME);
        System.out.println("------------------------------------------------");
        System.out.printf("%-5s %-9s %12s   %s%n", "SEAT", "TYPE", "PRICE", "STATUS");

        
        for (int i = 0; i < seatCount; i++) {
            seats[i].displayInfo();
        }
    }
 
    private static void bookSeats() {
        System.out.println("\n--- BOOK SEATS ---");
        viewSeats();

        Seat[] chosen = new Seat[seatCount];   
        int chosenCount = 0;

       
        while (true) {
            System.out.print("\nEnter seat number (or 0 to finish): ");
            String input = sc.nextLine().trim();

            if (input.equals("0")) {
                break;
            }
            if (input.isEmpty()) {
                System.out.println("Input cannot be empty.");
                continue;
            }

            Seat seat = findSeat(input);

            if (seat == null) {
                System.out.println("Seat " + input.toUpperCase() + " does not exist.");
            } else if (seat.isBooked()) {
                System.out.println("Seat " + seat.getSeatNumber() + " is already booked.");
            } else if (indexOf(chosen, chosenCount, seat) != -1) {
                System.out.println("Seat " + seat.getSeatNumber() + " is already in your list.");
            } else {
                
                if (confirm("Are you sure you want to select seat " + seat.getSeatNumber() + "? (Y/N): ")) {
                    
                    chosen[chosenCount] = seat;
                    chosenCount++;
                    System.out.printf("Added %s (%s) - PHP %.2f%n",
                            seat.getSeatNumber(), seat.getSeatType(), seat.getPrice());
                    
                    
                    if (!confirm("Do you want to book another seat? (Y/N): ")) {
                        break; 
                    }
                } else {
                    System.out.println("Seat " + seat.getSeatNumber() + " was not added.");
                }
            }
        }

        if (chosenCount == 0) {
            System.out.println("No seats selected. Returning to main menu.");
            return;
        }

       
        System.out.println("\n--- YOUR SELECTION ---");
        for (int i = 0; i < chosenCount; i++) {
            System.out.printf("%-5s %-9s PHP %8.2f%n",
                    chosen[i].getSeatNumber(),
                    chosen[i].getSeatType(),
                    chosen[i].getPrice());
        }
        System.out.printf("TOTAL: PHP %.2f%n", computeTotal(chosen, chosenCount));

        
        if (!confirm("Are you sure you want to confirm this booking? (Y/N): ")) {
            System.out.println("Booking cancelled. No seats were changed.");
            return;
        }

        for (int i = 0; i < chosenCount; i++) {
            Bookable b = chosen[i];   
            b.book();
        }

        
        printSummary(chosen, chosenCount);

        System.out.println("\nThank you for booking! Enjoy the event.");
    }
    
       private static void cancelBooking() {
        System.out.println("\n--- CANCEL A BOOKING ---");
        viewSeats();

        while (true) {
            System.out.print("\nEnter seat number to cancel (or 0 to finish): ");
            String input = sc.nextLine().trim();

            if (input.equals("0")) {
                break;
            }
            if (input.isEmpty()) {
                System.out.println("Input cannot be empty.");
                continue;
            }

            Seat seat = findSeat(input);

            if (seat == null) {
                System.out.println("Seat " + input.toUpperCase() + " does not exist.");
            } else if (!seat.isBooked()) {
                System.out.println("Seat " + seat.getSeatNumber() + " is not booked.");
            } else {
                
                if (confirm("Are you sure you want to cancel seat " + seat.getSeatNumber() + "? (Y/N): ")) {
                    
                    Bookable b = seat;        
                    b.cancel();
                    System.out.println("Booking for seat " + seat.getSeatNumber() + " cancelled. Seat is now OPEN.");
                    
                   
                    if (!confirm("Do you want to cancel another booking? (Y/N): ")) {
                        break; 
                    }
                } else {
                    System.out.println("Cancellation aborted for seat " + seat.getSeatNumber() + ".");
                }
            }
        }
    }

    private static double computeTotal(Seat[] list, int count) {
        double total = 0;
        for (int i = 0; i < count; i++) {
            total += list[i].getPrice();    
        }
        return total;
    }

    private static void printSummary(Seat[] chosen, int count) {
        double total = computeTotal(chosen, count);

        System.out.println("\n========== TICKET SUMMARY ==========");
        System.out.println("Event : " + EVENT_NAME);
        System.out.println("Date  : " + EVENT_DATE + "  " + EVENT_TIME);
        System.out.println("------------------------------------");
        for (int i = 0; i < count; i++) {
            System.out.printf("%-5s %-9s PHP %8.2f%n",
                    chosen[i].getSeatNumber(),
                    chosen[i].getSeatType(),
                    chosen[i].getPrice());
        }
        System.out.println("------------------------------------");
        System.out.println("Seats booked : " + count);
        System.out.printf("TOTAL        : PHP %.2f%n", total);
        System.out.println("Status update: the seat(s) above are now BOOKED.");
        System.out.println("====================================");
    }

    private static Seat findSeat(String seatNumber) {
        for (int i = 0; i < seatCount; i++) {
            if (seats[i].getSeatNumber().equalsIgnoreCase(seatNumber)) {
                return seats[i];
            }
        }
        return null;
    }

    private static int indexOf(Seat[] list, int count, Seat target) {
        for (int i = 0; i < count; i++) {
            if (list[i] == target) {
                return i;
            }
        }
        return -1;
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static boolean confirm(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim().toUpperCase();
            if (line.equals("Y") || line.equals("YES")) return true;
            if (line.equals("N") || line.equals("NO"))  return false;
            System.out.println("Please answer Y or N.");
        }
    }
}