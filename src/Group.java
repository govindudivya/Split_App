import java.util.*;

public class Group {
    private String groupId;
    private String groupName;
    private Set<String> users;
    private List<Expense> expenses;
    Map<String,Double> balances;

    public Map<String, Double> getBalances() {
        return balances;
    }

    public Group(String groupId, String groupName) {
        this.groupId = groupId;
        this.groupName = groupName;
        this.users = new HashSet<>();
        this.expenses = new ArrayList<>();
        this.balances = new HashMap<>();
    }
    //addExpenses
    public void addExpense(Expense expense){
        expenses.add(expense);
    }
    //add member to group
    public void addMember(String userId){
        users.add(userId);
    }
    //isMember?
    public boolean isMember(String userId){
        return users.contains(userId);
    }
    public String getGroupId() {
        return groupId;
    }

    public String getGroupName() {
        return groupName;
    }
    public Set<String> getUsers() {
        return users;
    }

    public List<Expense> getExpenses() {
        return expenses;
    }
}
