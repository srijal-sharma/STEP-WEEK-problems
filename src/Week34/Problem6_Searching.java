public class Problem6_Searching {

    static int floor(int[] arr, int target) {
        int ans = -1;

        for (int num : arr) {
            if (num <= target) ans = num;
        }
        return ans;
    }

    static int ceil(int[] arr, int target) {
        for (int num : arr) {
            if (num >= target) return num;
        }
        return -1;
    }

    public static void main(String[] args) {

        int[] arr = {10, 25, 50, 100};

        System.out.println("Floor: " + floor(arr, 30));
        System.out.println("Ceil: " + ceil(arr, 30));
    }
}