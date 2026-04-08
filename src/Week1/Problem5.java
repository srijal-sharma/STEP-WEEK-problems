import java.util.*;

public class Problem5 {

    HashMap<String, Integer> pageViews = new HashMap<>();
    HashMap<String, Set<String>> uniqueUsers = new HashMap<>();
    HashMap<String, Integer> sourceCount = new HashMap<>();

    // Process event
    public void processEvent(String url, String userId, String source) {

        // Page views
        pageViews.put(url, pageViews.getOrDefault(url, 0) + 1);

        // Unique users
        uniqueUsers.putIfAbsent(url, new HashSet<>());
        uniqueUsers.get(url).add(userId);

        // Traffic source
        sourceCount.put(source, sourceCount.getOrDefault(source, 0) + 1);
    }

    // Display dashboard
    public void showDashboard() {

        System.out.println("Top Pages:");

        List<Map.Entry<String, Integer>> list = new ArrayList<>(pageViews.entrySet());
        list.sort((a, b) -> b.getValue() - a.getValue());

        for (int i = 0; i < Math.min(3, list.size()); i++) {
            String url = list.get(i).getKey();
            int views = list.get(i).getValue();
            int unique = uniqueUsers.get(url).size();

            System.out.println((i + 1) + ". " + url + " - " + views + " views (" + unique + " unique)");
        }

        System.out.println("\nTraffic Sources:");
        for (String src : sourceCount.keySet()) {
            System.out.println(src + ": " + sourceCount.get(src));
        }
    }

    public static void main(String[] args) {

        Problem5 obj = new Problem5();

        obj.processEvent("/news", "user1", "google");
        obj.processEvent("/news", "user2", "facebook");
        obj.processEvent("/sports", "user1", "google");
        obj.processEvent("/news", "user1", "direct");

        obj.showDashboard();
    }
}