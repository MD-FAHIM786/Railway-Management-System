public class Admin extends User{
    private String adminCode;
    private RailwaySystem railwaySystem;
    public Admin(int id, String name, String password, String adminCode, RailwaySystem railwaySystem )
    {
        super(id,name,password);
        this.adminCode= adminCode;
        this.railwaySystem=railwaySystem;
    }
    public String getAdminCode() {
        return adminCode;
    }
    public void addTrain(Train train){
        railwaySystem.addTrain(train);
    }
    public void removeTrain(int trainId){
        railwaySystem.removeTrain(trainId);
    }
    public void setSchedule(int trainId, String time ){
        Train train = railwaySystem.findTrainById(trainId);
        if(train == null){
            System.out.println("Train not found");
        }
        else{
            train.setSchedule(time);
        }
    }
    @Override
    public void showMenu(){
        System.out.println("Admin Menu");
        System.out.println("1. Add train");
        System.out.println("2. Remove train");
        System.out.println("3. Set schedule");
    }
}
