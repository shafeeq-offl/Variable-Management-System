import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;

public class Transaction {

    private Database database;
    private Deque<Map<String, Integer>> transactions;

    public Transaction(Database database) {
        this.database = database;
        this.transactions = new ArrayDeque<>();
    }

    public void begin() {
        transactions.push(database.getData());
    }

    public boolean rollback() {
        if (transactions.isEmpty()) {
            return false;       // no transaction available
        }
        Map<String, Integer> lastTransaction = transactions.pop();
        database.restore(lastTransaction);
        return true;
    }

    public boolean commit() {
        if (transactions.isEmpty()) {
            return false;
        }
        transactions.clear();
        return true;
    }
}
