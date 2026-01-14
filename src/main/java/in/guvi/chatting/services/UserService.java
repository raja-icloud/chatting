package in.guvi.chatting.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class UserService {
    private static List<User> userList = new ArrayList<>();

    public User getUserById(Integer userId) {
        List<User> users = userList.stream().filter(u->u.getId().equals(userId)).toList();
        if(users.size() > 0) return users.get(0);
        return null;
    }

    public List<User> getAllUsers() {
        return userList;
    }

    public String createUser(User newUser) {
        Boolean isExist = userList.stream().filter(u->u.getId().equals(newUser.getId())).toList().size() > 0;
        if(isExist) return "User already exist";
        else {
            userList.add(newUser);
            return "User created successully";
        }
    }

    public String deleteUser(Integer userId) {
        Boolean isExist = userList.stream().filter(u->u.getId().equals(userId)).toList().size() > 0;
        if(!isExist) return "User not exist or already deleted";
        else {
            userList = userList.stream().filter(u-> !u.getId().equals(userId) ).toList();
            return "User deleted successfuly";
        }
    }
}
