import java.util.*;

public class Problem7 {

    HashMap<String, Integer> frequencyMap = new HashMap<>();

    // Add or update query
    public void addQuery(String query) {
        frequencyMap.put(query, frequencyMap.getOrDefault(query, 0) + 1);
    }

    // Search suggestions
    public List<String> search(String prefix) {

        List<String> result = new ArrayList<>();

        for (String query : frequencyMap.keySet()) {
            if (query.startsWith(prefix)) {
                result.add(query);
            }
        }

        // Sort by frequency (descending)
        result.sort((a, b) -> frequencyMap.get(b) - frequencyMap.get(a));

        return result;
    }

    public static void main(String[] args) {

        Problem7 obj = new Problem7();

        obj.addQuery("java");
        obj.addQuery("javascript");
        obj.addQuery("java tutorial");
        obj.addQuery("java");
        obj.addQuery("java tutorial");

        System.out.println("Suggestions: " + obj.search("jav"));
    }
}