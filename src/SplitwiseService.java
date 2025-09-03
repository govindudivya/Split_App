import java.util.List;
import java.util.Map;

public class SplitwiseService {
    private final UserManager userManager;
    private final GroupManager groupManager;
    private final ExpenseManager expenseManager;
    private final BalanceCalculator balanceCalculator;
    private final DebtSettler debtSettler;

    public SplitwiseService() {
        this.userManager = new UserManager();
        this.groupManager = new GroupManager(userManager);
        this.expenseManager = new ExpenseManager(userManager,groupManager);
        this.balanceCalculator = new BalanceCalculator(groupManager);
        this.debtSettler = new DebtSettler(balanceCalculator);
    }

    public void addUser(User user){
        userManager.addUser(user);
    }
    public void createGroup(String groupId,String groupName, List<String> users){
        groupManager.createGroup(groupId,groupName,users);
    }
    public void addEqualExpense(String groupId,String paidBy, double amount, List<String> user){
        expenseManager.addEqualExpense(groupId,paidBy,amount,user);
    }
    public void addExactExpense(String groupId,String paidBy, double amount, List<String> user,Map<String,Double> splitValues){
        expenseManager.addExactExpense(groupId,paidBy,amount,user,splitValues);
    }
    public void addPercentageExpense(String groupId,String paidBy, double amount, List<String> user,Map<String,Double> splitValues){
        expenseManager.addPercentageExpense(groupId,paidBy,amount,user,splitValues);
    }
    public Map<String,Double> getBalances(String groupId){
        return balanceCalculator.getBalances(groupId);
    }
    public List<Transaction> settleGroup(String groupId){
        return debtSettler.showTransactions(groupId);
    }
}
