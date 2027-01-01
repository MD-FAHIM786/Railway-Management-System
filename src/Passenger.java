public class Passenger extends User {
    private String destination;
    private RailwaySystem railwaySystem;
    private Ticket ticket;

    public Passenger(String userName, int userID, int password) {
        super(userName, userID, password);
    }

    public Passenger(String userName, int userID, int password, RailwaySystem railwaySystem) {
        super(userName, userID, password);
        this.railwaySystem = railwaySystem;
    }

    public void enterDestination(String destination) {
        this.destination = destination;
    }

    public Train findTrain() {
        if (railwaySystem == null) {
            return null;
        }
        return railwaySystem.findTrain(destination);
    }

    public Ticket selectSeat(Train train, int seatNo) {
        if (train == null || !train.bookSeat(seatNo)) {
            return null;
        }
        ticket = new Ticket(seatNo, this, train);
        return ticket;
    }

    public void confirmPayment(Payment payment) {
        if (payment != null) {
            payment.paymentInfo();
        }
    }

    public Ticket getTicket() {
        return ticket;
    }

    @Override
    public void showMenu()
    {
        System.out.println("Welcome to Passenger");
        System.out.println("Select destination");
    }
}
