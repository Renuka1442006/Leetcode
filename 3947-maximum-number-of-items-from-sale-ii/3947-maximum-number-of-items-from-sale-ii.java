import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;
        int maxFactor = 0;
        long minPrice = Long.MAX_VALUE;

        // Step 1: Find maximum factor and cheapest price
        for (int[] item : items) {
            maxFactor = Math.max(maxFactor, item[0]);
            minPrice = Math.min(minPrice, item[1]);
        }

        // Step 2: Count frequency of each factor
        int[] freq = new int[maxFactor + 1];

        for (int[] item : items) {
            freq[item[0]]++;
        }

        // Step 3: Count items whose factors are multiples
        int[] total = new int[maxFactor + 1];

        for (int f = 1; f <= maxFactor; f++) {
            for (int j = f; j <= maxFactor; j += f) {
                total[f] += freq[j];
            }
        }

        // Step 4: Store bonus opportunities grouped by price
        TreeMap<Integer, Long> bonus = new TreeMap<>();

        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];

            int gain = total[factor] - 1;

            if (gain > 0 && price < 2 * minPrice) {
                bonus.put(price, bonus.getOrDefault(price, 0L) + gain);
            }
        }

        // Step 5: Buy bonus copies from cheapest to expensive
        long remaining = budget;
        long ans = 0;

        for (Map.Entry<Integer, Long> entry : bonus.entrySet()) {
            int price = entry.getKey();
            long count = entry.getValue();

            long take = Math.min(count, remaining / price);

            ans += take * 2;
            remaining -= take * price;
        }

        // Step 6: Buy normal copies with leftover budget
        ans += remaining / minPrice;

        return (int) ans;
    }
}