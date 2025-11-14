import java.util.HashMap;

public class Duplicates {
    private HashMap<String, Integer> duplicatesMap;

    public Duplicates() {
        this.duplicatesMap = new HashMap<>();
    }

    public void addPlace(String key) {
        this.duplicatesMap.put(key, duplicatesMap.getOrDefault(key, 0) + 1);
    }

    public HashMap<String, Integer> getDuplicatesMap() {
        return this.duplicatesMap;
    }
}
