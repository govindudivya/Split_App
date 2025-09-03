import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        SplitwiseService service = new SplitwiseService();
        UserController userController = new UserController(service);
        ExpenseController expenseController = new ExpenseController(service);

        // --- User and Group Creation ---
        userController.createUser("A", "Alice","alice@gmail.com");
        userController.createUser("B", "Bob","bob@gmail.com");
        userController.createUser("C", "Charlie","char@gmail.com");
        userController.createUser("D", "David","dav@gmail.com"); // Add an extra user not in the initial group

        userController.createGroup("g1", "Goa Trip", Arrays.asList("A","B","C"));
        userController.createGroup("g2", "Dinner", Arrays.asList("A", "D")); // Another group


        expenseController.addEqualExpense("g1", "A", 300, Arrays.asList("A", "B", "C"));
        expenseController.addEqualExpense("g1", "B", 120, Arrays.asList("A", "B"));
        expenseController.addEqualExpense("g1", "C", 60, Arrays.asList("C"));

        expenseController.addEqualExpense("g2", "A", 50, Arrays.asList("A", "D"));
        expenseController.showBalances("g1");
        Map<String, Double> percentageSplit = new HashMap<>();
        percentageSplit.put("A", 40.0);
        percentageSplit.put("B", 20.0);
        percentageSplit.put("C", 40.0);
        expenseController.addPercentageExpense("g1", "C", 200, Arrays.asList("A", "B", "C"), percentageSplit);


        expenseController.showBalances("g1");
        expenseController.showTransactions("g1");


        expenseController.showBalances("g2");
        expenseController.showTransactions("g2");
   }
}