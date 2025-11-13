package hotelbooking.service;

import hotelbooking.dao.UserDao;
import hotelbooking.dao.UserDaoImpl;
import hotelbooking.model.User;

public class UserServiceImpl implements UserService {
    private UserDao userDao = new UserDaoImpl();

    @Override
    public User register(User user) throws Exception {
        if (userDao.findByEmail(user.getEmail()) != null) {
            throw new Exception("Email already exists!");
        }
        return userDao.save(user);
    }

    @Override
    public User getByEmail(String email) {
        return userDao.findByEmail(email);
    }
}
