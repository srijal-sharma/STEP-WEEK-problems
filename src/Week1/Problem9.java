import java.util.*;

public class Problem9 {

    // Two-sum
    public static void findTwoSum(int[] arr, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : arr) {
            int complement = target - num;

            if (map.containsKey(complement)) {
                System.out.println("Pair: " + num + " + " + complement);
            }

            map.put(num, 1);
        }
    }

    // Duplicate detection
    public static void detectDuplicates(int[] arr) {

        HashMap<Integer, Integer> freq = new HashMap<>();

        for (int num : arr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        for (int key : freq.keySet()) {
            if (freq.get(key) > 1) {
                System.out.println("Duplicate: " + key);
            }
        }
    }

    public static void main(String[] args) {

        int[] arr = {500, 300, 200, 500};

        findTwoSum(arr, 500);
        detectDuplicates(arr);
    }
}