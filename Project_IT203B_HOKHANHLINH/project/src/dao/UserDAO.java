package dao;

import model.User;

public class UserDAO {

    public void insert(User user) {
        System.out.println("Insert user: " + user.getEmail());
    }

    public User findByEmail(String email) {
        return null;
    }
}