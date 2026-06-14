import java.util.ArrayList;
import java.util.Scanner;

public class UserDatabase {
  ArrayList<User> users;
  public static void main(String[] args) {
    UserDatabase db = new UserDatabase();
    db.addUser(new User("lara", "croft"));
    db.addUser(new User("james", "bond"));

    Scanner sc = new Scanner(System.in);
    while(true){
      String input = sc.nextLine();
      String[] namePass = input.split(" ");
      db.addUser(new User(namePass[0], namePass[1]));
    }
  }
  public UserDatabase(){
    this.users = new ArrayList<>();
  }
  public void addUser(User u){
    this.users.add(u);
  }
}
