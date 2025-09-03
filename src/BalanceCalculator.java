import java.util.HashMap;
import java.util.Map;

public class BalanceCalculator {
    private final GroupManager groupManager;
    public BalanceCalculator(GroupManager groupManager) {
        this.groupManager = groupManager;
    }
    public Map<String,Double> getBalances(String groupId){
        Map<String,Double> balances = new HashMap<>();
        Group g = groupManager.getGroup(groupId);
        if(g==null){
            System.err.println("Group Doesnt exists");
            return balances;
        }
        for(String user:g.getUsers())
            balances.put(user,0.0);
        for(Expense e:g.getExpenses()){
            if(e.splitType==SplitType.EQUAL){
                double share = e.getAmount() / e.getUsers().size();
                for(String user:e.getUsers()){
                        balances.put(user, balances.get(user)-share);
                }
            }
            else if(e.splitType==SplitType.EXACT){
                for(String user:e.getUsers()){
                    double amt = e.splitValues.getOrDefault(user,0.0);
                    balances.put(user,balances.get(user)-amt);
                }
            }
            else if(e.splitType==SplitType.PERCENTAGE){
                for(String user:e.getUsers()){
                    double percentage = e.splitValues.getOrDefault(user,0.0);
                    double amt = (e.getAmount()*percentage) / 100.0;
                    balances.put(user, balances.get(user)-amt);
                }
            }
            balances.put(e.paidBy, balances.get(e.paidBy)+e.amount);
        }
        return balances;
    }
}
