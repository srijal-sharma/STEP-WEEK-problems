import java.util.*;

class DNSEntry {
    String ipAddress;
    long expiryTime;

    DNSEntry(String ipAddress, long ttlMillis) {
        this.ipAddress = ipAddress;
        this.expiryTime = System.currentTimeMillis() + ttlMillis;
    }
}

public class Problem3 {

    HashMap<String, DNSEntry> cache = new HashMap<>();
    int hits = 0;
    int misses = 0;

    // Resolve domain
    public String resolve(String domain) {

        if (cache.containsKey(domain)) {
            DNSEntry entry = cache.get(domain);

            if (System.currentTimeMillis() < entry.expiryTime) {
                hits++;
                return "Cache HIT → " + entry.ipAddress;
            } else {
                cache.remove(domain); // expired
            }
        }

        // Simulate DNS lookup
        String newIP = "192.168.1." + new Random().nextInt(100);
        cache.put(domain, new DNSEntry(newIP, 5000)); // TTL = 5 sec
        misses++;

        return "Cache MISS → " + newIP;
    }

    // Show stats
    public void getStats() {
        int total = hits + misses;
        double hitRate = (total == 0) ? 0 : (hits * 100.0 / total);

        System.out.println("Hits: " + hits);
        System.out.println("Misses: " + misses);
        System.out.println("Hit Rate: " + hitRate + "%");
    }

    public static void main(String[] args) throws InterruptedException {

        Problem3 dns = new Problem3();

        System.out.println(dns.resolve("google.com"));
        System.out.println(dns.resolve("google.com"));

        // Wait for TTL to expire
        Thread.sleep(6000);

        System.out.println(dns.resolve("google.com"));

        dns.getStats();
    }
}