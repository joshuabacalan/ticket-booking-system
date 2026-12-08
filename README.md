Ticket Booking System (OOPROG21 Final Project)

Section: 2E
Members: Joshua Bacalan and Franz Allecer Roluna

 About the Project
This is a Java console application for a small business. The program simulates booking seats for a movie night event called "Campus Movie Night: The Java Story" happening on Dec 12, 2026. 

When the program starts, it loads some sample seats into an array. The user can view the seats, book multiple seats at once, and cancel a booking. It calculates the total price based on seat types (Regular or VIP) and updates the status so a seat can't be booked twice.

 Features
- View all seats, showing their type, price, and if they are Open or Booked.
- Book one or more seats in a single transaction.
- Automatically calculates the total price.
- Validates user input (handles non-existent seat numbers, already booked seats, and invalid menu inputs).
- Option to cancel a booking (optional feature).

 How to Run
1. Open your terminal or command prompt in this folder.
2. Compile the files:
   `javac *.java`
3. Run the main program:
   `java BookingApp`
(Requires JDK 8 or newer. No external libraries needed.)
 Where we used the OOP Concepts
- Classes & Constructors: Found in all our files. We initialize seats with their data using constructors like `new RegularSeat("A1", 250.00)`.
- Encapsulation: We made the fields in `Seat.java` private. The status can only be changed through the `book()` and `cancel()` methods.
- Inheritance & Abstraction: We have an `abstract class Seat` and two subclasses, `RegularSeat` and `VipSeat`. They inherit from `Seat` and implement the abstract `getPrice()` method.
- Polymorphism: We store both Regular and VIP seats in the same `Seat[]` array. When we loop through it, calling `seats[i].displayInfo()`, Java knows which price to show automatically.
- Interfaces: We created the `Bookable` interface and used it in `BookingApp.java` with the code `Bookable b = chosen[i];` to call the book/cancel methods.

Contributions
- Joshua Lorenz Bacalan: Designed the overall OOP class structure (abstract class, subclasses, and interface). Wrote the entire core logic in `BookingApp.java`, including the menu loops, validation rules (handling invalid inputs and duplicate bookings), the booking/cancel processing, and the total computation and summary output. 
- Franz Allecer Roluna: Assisted with the class diagram, wrote the project documentation/README, and handled the manual testing to verify edge cases and debug the input validation.
