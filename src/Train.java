public class Train {
   private int trainID;
   private String trainName ;
   private String destintion;
   private int totalSeat;
   private String departureTime;
   private int totalSeats;
   private int availableSeats;
   public Train(int trainID,String trainName,String destintion,int totalSeat,String departureTime,int availableSeats) {
      this.trainID = trainID;
      this.trainName = trainName;
      this.destintion = destintion;
      this.totalSeat = totalSeat;
      this.departureTime = departureTime;
      this.totalSeats = totalSeat;
      this.availableSeats = availableSeats;
   }

   public String getDestintion() {
      return destintion;
   }
 public void setSchedule(int Time) {
    this.Time=Time ;
 }
 public int checkSeats(){
    return availableSeats;
 }
  public boolean bookSeat(int seatNo){}





}
