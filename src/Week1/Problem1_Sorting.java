import java.util.*;

class TransactionSort {
    String id;
    double fee;
    String time;

    TransactionSort(String id, double fee, String time) {
        this.id = id;
        this.fee = fee;
        this.time = time;
    }
}

public class Problem1_Sorting {

    static void bubbleSort(List<TransactionSort> list) {
        int n = list.size();

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (list.get(j).fee > list.get(j + 1).fee) {
                    Collections.swap(list, j, j + 1);
                }
            }
        }
    }

    public static void main(String[] args) {
        List<TransactionSort> list = new ArrayList<>();

        list.add(new TransactionSort("id1", 10.5, "10:00"));
        list.add(new TransactionSort("id2", 25.0, "09:30"));
        list.add(new TransactionSort("id3", 5.0, "10:15"));

        bubbleSort(list);

        for (TransactionSort t : list) {
            System.out.println(t.id + " " + t.fee);
        }
    }
}