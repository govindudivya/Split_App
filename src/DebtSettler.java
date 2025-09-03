import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class DebtSettler {
    private final BalanceCalculator balanceCalculator;

    public DebtSettler(BalanceCalculator balanceCalculator) {
        this.balanceCalculator = balanceCalculator;
    }
    public List<Transaction> showTransactions(String groupId){
        List<Transaction> res = new ArrayList<>();
        PriorityQueue<Map.Entry<String,Double>> creditors = new PriorityQueue<>((a,b)->Double.compare(b.getValue(),a.getValue()));
        PriorityQueue<Map.Entry<String,Double>> debtors = new PriorityQueue<>((a,b)->Double.compare(a.getValue(),b.getValue()));
        Map<String,Double> bal = balanceCalculator.getBalances(groupId);
        for(var entry:bal.entrySet()){
            if(entry.getValue()>0.01)
                creditors.add(entry);
            else if(entry.getValue()<-0.01)
                debtors.add(entry);
        }
        while (!creditors.isEmpty() && !debtors.isEmpty()){
            var cred = creditors.poll();
            var debt = debtors.poll();

            double settle = Math.min(cred.getValue(),-debt.getValue());
            res.add(new Transaction(debt.getKey(),cred.getKey(),settle));

            double newcred = cred.getValue()-settle;
            double newdebt = debt.getValue()+settle;
            if(newcred>0.01)
                creditors.add(Map.entry(cred.getKey(),newcred));
            if(newdebt<-0.01)
                debtors.add(Map.entry(debt.getKey(), newdebt));
        }

        return res;
    }
}
