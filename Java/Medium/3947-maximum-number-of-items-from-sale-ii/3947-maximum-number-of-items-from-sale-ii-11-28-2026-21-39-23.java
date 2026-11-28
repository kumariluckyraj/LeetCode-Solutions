
import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        int maxFactor = 0;
        int minPrice = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            maxFactor = Math.max(maxFactor, items[i][0]);
            minPrice = Math.min(minPrice, items[i][1]);
        }

        // Count frequency of each factor
        int[] freq = new int[maxFactor + 1];

        for (int i = 0; i < n; i++) {
            freq[items[i][0]]++;
        }

        // Count how many items have factors divisible by i
        for (int i = 1; i <= maxFactor; i++) {
            for (int j = 2 * i; j <= maxFactor; j += i) {
                freq[i] += freq[j];
            }
        }

        // Sort items by price
        Arrays.sort(items, (a, b) -> Integer.compare(a[1], b[1]));

        long ans = 0;
        long remaining = budget;

        for (int i = 0; i < n; i++) {
            int factor = items[i][0];
            int price = items[i][1];

            // Skip items that are not profitable
            if (price >= 2L * minPrice) {
                break;
            }

            // Number of free items this type can unlock
            int gain = freq[factor] - 1;

            if (gain <= 0) {
                continue;
            }

            // Buy as many boosted copies as possible
            long take = Math.min(gain, remaining / price);

            ans += take * 2;
            remaining -= take * price;
        }

        // Spend remaining budget on cheapest items
        ans += remaining / minPrice;

        return (int) ans;
    }
}
