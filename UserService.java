package hotelbooking.service;

import hotelbooking.model.User;

public interface UserService {
    User register(User user) throws Exception;
    User getByEmail(String email);
}
