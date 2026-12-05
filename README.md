# Ticket Booking System
A menu-driven Java console application that sells seats for a single event. It was built as the final semester project for IT-OOPROG21.

## Members
Juriel David Villacampa BSIT 2A 

Heart Davy Galabo BSIT 2A 

## Features
- Shows all seats with their type, price, and status (Open or Booked)
- Lets the user choose one or more seats, one at a time, until they enter 0
- Rejects seats that don't exist, seats that are already booked, and duplicate seats within one booking
- Asks for a YES or NO confirmation before booking
- Prints a ticket with the event name, date, time, each seat's price, and the total
- Handles invalid menu choices without crashing

## Menu
[V] View seats

[B] Book seats 

[E] Exit

Letters are not case-sensitive, so v, b, and e also work.

## Pricing
Seat type: Regular and VIP
      
Price (pesos):

Regular - 1000 pesos

VIP - 3000 pesos

## Project Structure
TicketBookingSystem

- Bookable.java      Interface with book() and cancel()
- Seat.java          Abstract parent class implementing Bookable
- RegularSeat.java   Seat subclass, priced at 250.00
- VipSeat.java       Seat subclass, priced at 500.00
- Main.java          Main class with the menu and booking workflow
- README.md

## Class Diagram
        <<interface>>
          Bookable
        + book()
        + cancel()
              ▲
              │ implements
              │
        <<abstract>>
           Seat
  - number : String
  - type : String
  - booked : boolean
  + getNumber()
  + getType()
  + getStatus()
  + isBooked()
  + book()
  + cancel()
  + getPrice() : double  (abstract)
          ▲
          │ extends
     ┌────┴────┐
RegularSeat   VipSeat
+ getPrice()  + getPrice()

Main holds a Seat[] array and calls each seat's getPrice() and getStatus() through the Seat type. Booking goes through the Bookable reference.

## OOP Concepts Used
- Classes and constructors: Seat, RegularSeat, VipSeat, and Main are created with meaningful data, such as new VipSeat("V1").
- Encapsulation: Seat number, type, and booked status are private. They change only through book() and cancel().
- Inheritance and abstraction: Seat is an abstract class with two subclasses and an abstract getPrice() method.
- Polymorphism: Main loops over a Seat[] array and calls each seat's own getPrice().
- Interfaces: Bookable defines the booking contract, and book() is called through a Bookable reference.

## How to Compile and Run
1. Clone the repository or open the project folder.
2. Open a terminal in the folder containing the .java files.
3. Compile:
   javac.java
4. Run:
   java Main
   
Requires Java 14 or newer, because the menu uses arrow-style switch statements.

## Sample Run
[V] View seats 

[B] Book seats 

[E] Exit

Choose: B

Enter seat numbers one at a time. 

Enter 0 to finish.

Seat number (or 0 to finish): V1
Added seat V1.

Seat number (or 0 to finish): A2
Added seat A2.

Seat number (or 0 to finish): 0

Confirm booking of 2 seat(s)? (YES/NO): YES

## Contributions
Juriel David Villacampa - Added subclasses and organized all the codes.

Heart Davy Galabo -  Added the main class, the parent class, and updated the README.
