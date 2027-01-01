public class RailwaySystem {
    private Train[] trains = new Train[50];
    private int count = 0;
    public void addTrain( Train train){
        if (train == null) {
            System.out.println("Train cannot be null");
        } else if (count >= trains.length) {
            System.out.println("No more trains can be added");
        } else {
            trains[count]= train;
            count++;
            System.out.println("Train added ");
        }
    }
    public void removeTrain (int trainId){
        for(int i=0; i<count; i++){
            if (trains[i].getTrainId() == trainId) {
                trains[i] = trains[count - 1];
                count--;
                System.out.print("Train removed");
                return;
            }
        }
        System.out.println("train not found");
    }
    public Train findTrain(String destination){
        for(int i=0; i<count; i++){
            if (trains[i].getDestination().equals(destination)){
                return trains[i];
            }
        }
        return null;
    }
    public Train findTrainById(int trainId){
        for(int i=0; i<count; i++){
            if(trains[i].getTrainId() == trainId) {
                return trains[i];
            }
        }
        return null;
    }

}
