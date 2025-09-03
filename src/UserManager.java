import java.util.HashMap;
import java.util.Map;

public class UserManager {
    private final Map<String,User> users = new HashMap<>();

    public void addUser(User user){
        users.put(user.getUserId(),user);
    }

    public User getUser(String userId){
        return users.get(userId);
    }
    public boolean userExists(String userId){
        return users.containsKey(userId);
    }
}
