import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupManager {
    private final Map<String,Group> groups = new HashMap<>();
    private final UserManager userManager;

    public GroupManager(UserManager userManager) {
        this.userManager = userManager;
    }

    //create New Group
    public void createGroup(String groupId, String groupName, List<String> userIds){
        Group group = new Group(groupId,groupName);
        for(String u1:userIds){
            if(!userManager.userExists(u1))
                System.err.println(u1+" doesn't exists");
            group.addMember(u1);
        }
        groups.put(groupId,group);
    }
    public Group getGroup(String groupId){
        return groups.get(groupId);
    }
    public boolean groupExists(String groupId){
        return groups.containsKey(groupId);
    }
}
