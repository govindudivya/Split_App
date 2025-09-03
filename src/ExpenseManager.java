import java.util.List;
import java.util.Map;

public class ExpenseManager {
    private final UserManager userManager;
    private final GroupManager groupManager;

    public ExpenseManager(UserManager userManager, GroupManager groupManager) {
        this.userManager = userManager;
        this.groupManager = groupManager;
    }

    public void addExpense(String groupId,String paidBy, double amount, List<String> userIds,SplitType splitType,
                           Map<String,Double> splitValues){
        if(!userManager.userExists(paidBy)){
            System.err.println("Error: Payer user doesnt exists - "+ paidBy);
            return;
        }
        if(!groupManager.groupExists(groupId)){
            System.err.println("Error: Group doesnt exists - "+ groupId);
            return;
        }
        Expense expense = new Expense(paidBy,amount,userIds,splitType,splitValues);
        groupManager.getGroup(groupId).addExpense(expense);

    }
    public void addEqualExpense(String groupId,String paidBy, double amount, List<String> userIds){
        addExpense(groupId,paidBy,amount,userIds,SplitType.EQUAL,null);
    }
    public void addExactExpense(String groupId,String paidBy, double amount, List<String> userIds,Map<String,Double> splitValues){
        addExpense(groupId,paidBy,amount,userIds,SplitType.EXACT,splitValues);
    }
    public void addPercentageExpense(String groupId,String paidBy, double amount, List<String> userIds,Map<String,Double> splitValues){
        addExpense(groupId,paidBy,amount,userIds,SplitType.PERCENTAGE,splitValues);
    }

}
