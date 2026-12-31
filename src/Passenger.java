public class Passenger extends User {
String destination;
public Passenger(String userName,int userID, int password) {
    super(userName, userID, password);
}
public void enterDestination(String destination) {
    this.destination = destination;
}
public void selectSeat(int seatNo){

}
public void confirmPayment(Payment payment){
}
@Override
public void showMenu()
{
    System.out.println("Welcome to Passenger");
    System.out.println("Select destination");
}
}
