import java.util.*;

class LRUCache extends LinkedHashMap<Integer, String> {

    int capacity;

    LRUCache(int capacity) {
        super(capacity, 0.75f, true); // access-order
        this.capacity = capacity;
    }

    protected boolean removeEldestEntry(Map.Entry<Integer, String> eldest) {
        return size() > capacity;
    }
}

public class Problem10 {

    public static void main(String[] args) {

        LRUCache cache = new LRUCache(3);

        cache.put(1, "Video1");
        cache.put(2, "Video2");
        cache.put(3, "Video3");

        cache.get(1); // access → makes it recent

        cache.put(4, "Video4"); // removes least used

        System.out.println(cache);
    }
}