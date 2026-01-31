import p2e1.*;

public class Main {
    public static void main(String[] args) {
        User user1 = new User("Dossymzhan", "doskz0306@gmail.com","admin");
        User user2 = new User("Amanat", "ka1andr@gmail.com","user");


        UserManager um = new UserManager();
        um.addUser(user1);
        um.addUser(user2);
        um.deleteUser(user1);

        user2.setRole("admin");
        um.updateUser(0, user2);
    }
}