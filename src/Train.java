public class Train {
   private int trainID;
   private String trainName;
   private String destination;
   private String departureTime;
   private int totalSeats;
   private int availableSeats;

   public Train(int trainID, String trainName, String destination, int totalSeats, String departureTime, int availableSeats) {
      this.trainID = trainID;
      this.trainName = trainName;
      this.destination = destination;
      this.departureTime = departureTime;
      this.totalSeats = totalSeats;
      this.availableSeats = availableSeats;
   }

   public int getTrainId() {
      return trainID;
   }

   public String getTrainName() {
      return trainName;
   }

   public String getDestination() {
      return destination;
   }

   public void setSchedule(String time) {
      this.departureTime = time;
   }

   public String getDepartureTime() {
      return departureTime;
   }

   public int checkSeats(){
      return availableSeats;
   }

   public boolean bookSeat(int seatNo){
      if (seatNo < 1 || seatNo > totalSeats || availableSeats <= 0) {
         return false;
      }
      availableSeats--;
      return true;
   }
}
