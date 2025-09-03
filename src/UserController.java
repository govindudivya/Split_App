import java.util.List;

public class UserController {
    private final SplitwiseService splitwiseService;

    public UserController(SplitwiseService splitwiseService) {
        this.splitwiseService = splitwiseService;
    }
    public void createUser(String userId,String name,String mailId){
        splitwiseService.addUser(new User(userId,name,mailId));
    }
    public void createGroup(String groupId, String groupName, List<String> users){
        splitwiseService.createGroup(groupId,groupName,users);
    }
}
