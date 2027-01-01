# Railway Management System

A Java console application for modeling core railway booking operations, including users, passengers, administrators, trains, tickets, and payment methods.

## Features

- Passenger and administrator user roles
- Passenger registration and login
- Destination selection and seat selection
- Train creation, removal, scheduling, and seat availability
- Ticket and booking confirmation records
- Card and mobile payment interfaces
- Basic payment confirmation output

## Project Structure

```text
src/
  Admin.java
  BookingConfirmation.java
  Cardpayment.java
  MobilePayment.java
  Passenger.java
  Payment.java
  Ticket.java
  Train.java
  User.java
```

## Main Classes

- `User` defines shared registration, login, and menu behavior.
- `Passenger` represents a passenger and handles destination and seat selection.
- `Admin` manages trains and schedules.
- `Train` stores train details, schedule information, and seat availability.
- `Ticket` represents a ticket and its passenger.
- `Payment` defines the payment contract.
- `Cardpayment` and `MobilePayment` provide payment interface variants.
- `BookingConfirmation` combines card and mobile payment behavior and displays confirmation details.

## Requirements

- Java Development Kit (JDK) 8 or newer
- IntelliJ IDEA or another Java IDE

## Run the Project

1. Open the project directory in IntelliJ IDEA.
2. Open the `src` folder as the Java source directory.
3. Build the project with the IDE.
4. Use the IDE to run the intended application entry point.

## Development Status

This is a class-based project currently under development. Some methods are incomplete and references to a railway system service need to be completed before the application can provide a fully functional booking workflow.

## License

This project is licensed under the [MIT License](License.md).

