import java.util.*;

class AssetSort {
    String name;
    int returnRate;

    AssetSort(String n, int r) {
        name = n;
        returnRate = r;
    }
}

public class Problem4_Sorting {

    public static void main(String[] args) {

        List<AssetSort> list = new ArrayList<>();

        list.add(new AssetSort("AAPL", 12));
        list.add(new AssetSort("TSLA", 8));
        list.add(new AssetSort("GOOG", 15));

        list.sort((a, b) -> b.returnRate - a.returnRate);

        for (AssetSort a : list) {
            System.out.println(a.name + " " + a.returnRate);
        }
    }
}