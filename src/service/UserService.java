package service;
import model.User;
import java.util.ArrayList;

public class UserService {
    private ArrayList<User> users = new ArrayList<>();

    public boolean createUser(User user) {

 
    for (User u : users) {
        if (u.getId() == user.getId()) {
            return false; // ID ซ้ำ
        }
    }

   
    if (user.getName().isEmpty()) {
        return false;
    }

   
    if (!user.getEmail().contains("@")) {
        return false;
    }

    users.add(user);
    return true;
    }

    public void deleteUser(int id) {
        users.removeIf(user -> user.getId() == id);
    }
}