package p2e1;

import java.util.List;
import java.util.ArrayList;


public class UserManager{

    private List<User> users = new ArrayList<>();

    public void addUser(User user){
        users.add(user);
        System.out.println("User added: " + user);
    }
    public void deleteUser(User user){
        users.remove(user);
        System.out.println("User removed: " + user);
    }
    public void updateUser(int id, User user){
        users.set(id, user);
        System.out.println("User updated: " + user);
    }
}