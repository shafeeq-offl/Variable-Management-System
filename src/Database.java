import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Database {

    private Map<String, Integer> data;

    public Database() {
        this.data = new HashMap<>();
    }

    public void set(String variable, int value) {
        data.put(variable, value);
    }

    public Integer get(String variable) {
        return data.get(variable);
    }

    public void unset(String variable) {
        data.remove(variable);
    }

    public int numEqualsTo(int target) {
        return (int) data.values()
                .stream()
                .filter(value -> Objects.equals(value, target))
                .count();
    }

    // gives the snapshot of the data
    public Map<String, Integer> getData() {
        return new HashMap<>(data);
    }

    // restore the data hashmap
    public void restore(Map<String, Integer> data) {
        this.data.clear();
        this.data.putAll(data);
    }
}
