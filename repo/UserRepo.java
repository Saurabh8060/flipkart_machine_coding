package repo;

import domain.User;
import java.util.*;

public class UserRepo {
    private Map<String, User> users = new HashMap<>();

    public void save(User user) {
        users.put(user.getName(), user);
    }

    public User get(String name) {
        return users.get(name);
    }
}