public abstract class User {
    private String userName;
    private int userID;
    private int password;
    public User(String userName, int userID, int password) {
        this.userName = userName;
        this.userID = userID;
        this.password = password;
    }
    public void registerUser() {
        System.out.println("Registration Successful");
    }
    public boolean loginUser(int userID, int password) {
        if (userID == this.userID && password == this.password) {
            return true;
        }
        else{
            return false;
        }

    }
public  String getUserName() {
    return userName;
}
public abstract void showMenu();



}
