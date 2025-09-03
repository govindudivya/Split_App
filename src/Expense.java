import java.util.*;

public class Expense {
    private final String expenseId;
    String paidBy;
    double amount;
    List<String> users;
    SplitType splitType;


    public SplitType getSplitType() {
        return splitType;
    }

    public Map<String, Double> getSplitValues() {
        return splitValues;
    }

    Map<String,Double> splitValues = new HashMap<>();

    public String getExpenseId() {
        return expenseId;
    }

    public String getPaidBy() {
        return paidBy;
    }

    public double getAmount() {
        return amount;
    }

    public List<String> getUsers() {
        return users;
    }

    public Expense(String paidBy, double amount, List<String> users,SplitType splitType, Map<String,Double> splitValues) {
        this.paidBy = paidBy;
        this.amount = amount;
        this.users = users;
        this.splitType = splitType;
        this.splitValues = splitValues;
        this.expenseId = UUID.randomUUID().toString();
    }
}
