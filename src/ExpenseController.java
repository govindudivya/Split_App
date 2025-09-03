import java.util.List;
import java.util.Map;
public class ExpenseController {
    private final SplitwiseService splitwiseService;

    public ExpenseController(SplitwiseService splitwiseService) {
        this.splitwiseService = splitwiseService;
    }
    public void addEqualExpense(String groupId, String paidBy, double amount, List<String> user){
        splitwiseService.addEqualExpense(groupId,paidBy,amount,user);
    }
    public void addExactExpense(String groupId, String paidBy, double amount, List<String> user,Map<String,Double> splitValues){
        splitwiseService.addExactExpense(groupId,paidBy,amount,user,splitValues);
    }
    public void addPercentageExpense(String groupId, String paidBy, double amount, List<String> user,Map<String,Double> splitValues){
        splitwiseService.addPercentageExpense(groupId,paidBy,amount,user,splitValues);
    }
    public void showBalances(String groupId){
        Map<String,Double> bal = splitwiseService.getBalances(groupId);
        for(var entry:bal.entrySet())
            System.out.println(entry.getKey()+" - "+entry.getValue());
    }
    public void showTransactions(String groupId){
        List<Transaction> transactions = splitwiseService.settleGroup(groupId);
        for(Transaction t:transactions)
            System.out.println(t);
    }
}
