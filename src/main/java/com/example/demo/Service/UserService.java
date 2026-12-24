package com.example.demo.Service;

import com.example.demo.Model.User;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;

@Service
public class UserService {
    ArrayList<User> users = new ArrayList<>();

    private static int usersCounter = 1;
    public ArrayList<User> getUsers(){
        return users;
    }

    public void addUser(User user){
        user.setID(usersCounter);
        users.add(user);
        usersCounter++;
    }

    public boolean updateUser(int ID, User newUser){
        for (User user: users){
            if (user.getID() == ID){
                user.setFirstName(newUser.getFirstName());
                user.setLastName(newUser.getLastName());
                user.setAge(newUser.getAge());
                user.setPassword(newUser.getPassword());
                user.setEmail(newUser.getEmail());
                return true;
            }
        }
        return false;
    }

    public boolean deleteUser(int ID){
        for (int i=0; i < users.size(); i++){
            if (users.get(i).getID() == ID){
                users.remove(i);
                return true;
            }
        }
        return false;
    }

    public ArrayList<User> searchUsersByAgeRange(@PathVariable int min, @PathVariable int max){
        ArrayList<User> usersWithinAgeGroup = new ArrayList<>();
        for (User user: users){
            if (user.getAge() >= min && user.getAge() <= max){
                usersWithinAgeGroup.add(user);
            }
        }
        return usersWithinAgeGroup;
    }
}
