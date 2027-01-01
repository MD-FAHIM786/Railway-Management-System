public class Driver {
    public static void main(String[] args) {
        RailwaySystem railwaySystem = new RailwaySystem();

        Admin admin = new Admin(1, "Admin", 1234, "ADMIN-001", railwaySystem);
        admin.showMenu();
        admin.addTrain(new Train(101, "City Express", "Central City", 120, "08:00", 120));
        admin.setSchedule(101, "08:30");

        Passenger passenger = new Passenger("Alex", 1001, 5678, railwaySystem);
        passenger.registerUser();
        if (!passenger.loginUser(1001, 5678)) {
            System.out.println("Passenger login failed");
            return;
        }

        passenger.showMenu();
        passenger.enterDestination("Central City");

        Train train = passenger.findTrain();
        if (train == null) {
            System.out.println("No train found for the selected destination");
            return;
        }

        Ticket ticket = passenger.selectSeat(train, 1);
        if (ticket == null) {
            System.out.println("Unable to book the selected seat");
            return;
        }

        Payment payment = new BookingConfirmation("TEST-MOBILE", "TEST-CARD");
        payment.pay(25.00);
        passenger.confirmPayment(payment);

        System.out.println("Booking confirmed");
        System.out.println("Ticket ID: " + ticket.getTicketId());
        System.out.println("Passenger: " + ticket.getPassengerName());
        System.out.println("Train: " + train.getTrainName());
        System.out.println("Destination: " + train.getDestination());
        System.out.println("Departure: " + train.getDepartureTime());
        System.out.println("Available seats: " + train.checkSeats());
    }
}
