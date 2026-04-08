import java.util.*;

public class Problem2 {

    HashMap<String, Integer> stock = new HashMap<>();
    HashMap<String, Queue<Integer>> waitingList = new HashMap<>();

    // Add product
    public void addProduct(String productId, int quantity) {
        stock.put(productId, quantity);
        waitingList.put(productId, new LinkedList<>());
    }

    // Purchase item (thread-safe)
    public synchronized String purchaseItem(String productId, int userId) {

        int available = stock.getOrDefault(productId, 0);

        if (available > 0) {
            stock.put(productId, available - 1);
            return "Success! Remaining stock: " + (available - 1);
        } else {
            Queue<Integer> queue = waitingList.get(productId);
            queue.add(userId);
            return "Out of stock. Added to waiting list. Position: " + queue.size();
        }
    }

    // Check stock
    public int checkStock(String productId) {
        return stock.getOrDefault(productId, 0);
    }

    // Show waiting list
    public void showWaitingList(String productId) {
        Queue<Integer> queue = waitingList.get(productId);
        System.out.println("Waiting List: " + queue);
    }

    public static void main(String[] args) {

        Problem2 obj = new Problem2();

        obj.addProduct("IPHONE15", 2);

        System.out.println("Stock: " + obj.checkStock("IPHONE15"));

        System.out.println(obj.purchaseItem("IPHONE15", 101));
        System.out.println(obj.purchaseItem("IPHONE15", 102));
        System.out.println(obj.purchaseItem("IPHONE15", 103));

        obj.showWaitingList("IPHONE15");
    }
}