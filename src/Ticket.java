public class Ticket {
    private int ticketId;
    private String passengerName;
    private Passenger passenger;
    private Train train;

    public Ticket(int ticketId, Passenger passenger, Train train) {
        this.ticketId = ticketId;
        this.passenger = passenger;
        this.passengerName = passenger == null ? null : passenger.getUserName();
        this.train = train;
    }

    public int getTicketId() {
        return ticketId;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public Train getTrain() {
        return train;
    }

    public String getPassengerName() {
        return passengerName;
    }
}
