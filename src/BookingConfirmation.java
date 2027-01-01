public class BookingConfirmation implements MobilePayment, Cardpayment {
    private final String mobileNumber;
    private final String cardNumber;

    BookingConfirmation(String mobileNumber, String cardNumber) {
        this.mobileNumber = mobileNumber;
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Payment amount: " + amount);
    }

    @Override
    public void paymentInfo() {
        System.out.println("Mobile number: " + mobileNumber);
        System.out.println("Card number: " + cardNumber);
    }
}
