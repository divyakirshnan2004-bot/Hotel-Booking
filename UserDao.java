package hotelbooking.dao;

import hotelbooking.model.User;

public interface UserDao {
    User save(User user);
    User findByEmail(String email);
    User findById(Long id);
}
