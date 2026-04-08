import java.util.*;

class ClientSort {
    String name;
    int risk;

    ClientSort(String name, int risk) {
        this.name = name;
        this.risk = risk;
    }
}

public class Problem2_Sorting {

    static void insertionSortDesc(ClientSort[] arr) {
        for (int i = 1; i < arr.length; i++) {
            ClientSort key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j].risk < key.risk) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        ClientSort[] arr = {
                new ClientSort("A", 20),
                new ClientSort("B", 50),
                new ClientSort("C", 80)
        };

        insertionSortDesc(arr);

        for (ClientSort c : arr) {
            System.out.println(c.name + " " + c.risk);
        }
    }
}