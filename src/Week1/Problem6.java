import java.util.*;

class TokenBucket {
    int tokens;
    int maxTokens;
    long lastRefillTime;

    TokenBucket(int maxTokens) {
        this.maxTokens = maxTokens;
        this.tokens = maxTokens;
        this.lastRefillTime = System.currentTimeMillis();
    }
}

public class Problem6 {

    HashMap<String, TokenBucket> map = new HashMap<>();
    int LIMIT = 5; // max requests

    public boolean checkRateLimit(String clientId) {

        map.putIfAbsent(clientId, new TokenBucket(LIMIT));
        TokenBucket bucket = map.get(clientId);

        long currentTime = System.currentTimeMillis();

        // refill tokens every 10 seconds (simple logic)
        if (currentTime - bucket.lastRefillTime > 10000) {
            bucket.tokens = bucket.maxTokens;
            bucket.lastRefillTime = currentTime;
        }

        if (bucket.tokens > 0) {
            bucket.tokens--;
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {

        Problem6 obj = new Problem6();

        for (int i = 1; i <= 7; i++) {
            boolean allowed = obj.checkRateLimit("client1");
            System.out.println("Request " + i + ": " + (allowed ? "Allowed" : "Denied"));
        }
    }
}