import java.util.*;

class Item {
    int value, weight;
    Item(int v, int w) {
        value = v;
        weight = w;
    }
}
public class fractional {
    public static void main(String[] args) {
        Item[] items = { new Item(60,10), new Item(100,20), new Item(120,30) };
        int W = 50;
        double maxValue = knapSack(items, W);
        System.out.println("Maximum value in knapsack = " + maxValue);
    }

    static double knapSack(Item[] arr, int W) {
        Arrays.sort(arr, (a, b) -> Double.compare((double)b.value/b.weight, (double)a.value/a.weight));
        double totalValue = 0.0;

        for (Item i : arr) {
            if (W == 0) break;
            if (i.weight <= W) {
                totalValue += i.value;
                W -= i.weight;
            } else {
                totalValue += ((double)i.value / i.weight) * W;
                W = 0;
            }
        }
        return totalValue;
    }
}
