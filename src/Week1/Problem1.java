import java.util.*;

public class Problem1 {

    HashMap<String, Integer> userMap = new HashMap<>();
    HashMap<String, Integer> attemptCount = new HashMap<>();

    // Check availability
    public boolean checkAvailability(String username) {
        attemptCount.put(username, attemptCount.getOrDefault(username, 0) + 1);
        return !userMap.containsKey(username);
    }

    // Register user
    public void register(String username, int userId) {
        userMap.put(username, userId);
    }

    // Suggest alternatives
    public List<String> suggestAlternatives(String username) {
        List<String> list = new ArrayList<>();

        for (int i = 1; i <= 3; i++) {
            String newName = username + i;
            if (!userMap.containsKey(newName)) {
                list.add(newName);
            }
        }

        list.add(username.replace("_", "."));

        return list;
    }

    // Get most attempted username
    public String getMostAttempted() {
        String maxUser = "";
        int max = 0;

        for (String key : attemptCount.keySet()) {
            if (attemptCount.get(key) > max) {
                max = attemptCount.get(key);
                maxUser = key;
            }
        }

        return maxUser;
    }

    public static void main(String[] args) {
        Problem1 obj = new Problem1();

        obj.register("Srijal", 1);

        System.out.println("Available: " + obj.checkAvailability("Srijal"));
        System.out.println("Suggestions: " + obj.suggestAlternatives("Srijal"));
        System.out.println("Most Attempted: " + obj.getMostAttempted());
    }
}