package service;

import dao.UserDAO;
import model.User;
import util.BCryptUtil;

public class AuthService {

    UserDAO userDAO = new UserDAO();

    public void register(User user) {
        user.setPassword(BCryptUtil.hashPassword(user.getPassword()));
        userDAO.insert(user);
    }

    public User login(String email, String password) {
        User user = userDAO.findByEmail(email);
        if (user != null && BCryptUtil.checkPassword(password, user.getPassword())) {
            return user;
        }
        return null;
    }
}