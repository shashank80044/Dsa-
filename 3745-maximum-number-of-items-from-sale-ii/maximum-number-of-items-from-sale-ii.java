import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        int maxF = 0;
        long minPrice = Long.MAX_VALUE;

        // Find maximum factor and minimum price
        for (int[] item : items) {
            maxF = Math.max(maxF, item[0]);
            minPrice = Math.min(minPrice, item[1]);
        }

        // Frequency of each factor
        int[] freq = new int[maxF + 1];

        for (int[] item : items) {
            freq[item[0]]++;
        }

        // Calculate free-copy limit for each factor
        int[] gain = new int[maxF + 1];

        for (int i = 1; i <= maxF; i++) {
            for (int j = i; j <= maxF; j += i) {
                gain[i] += freq[j];
            }
        }

        // Sort items by increasing price
        Arrays.sort(items, (a, b) ->
            Integer.compare(a[1], b[1])
        );

        long remaining = budget;
        long ans = 0;

        // Purchase boosted copies first
        for (int[] item : items) {

            int factor = item[0];
            int price = item[1];

            if (price >= 2L * minPrice) {
                break;
            }

            // Exclude the item itself
            int freeLimit = gain[factor] - 1;

            if (freeLimit == 0) {
                continue;
            }

            // Maximum boosted copies affordable
            long take = Math.min(
                freeLimit,
                remaining / price
            );

            ans += 2L * take;
            remaining -= take * price;
        }

        // Buy normal copies using remaining budget
        ans += remaining / minPrice;

        return (int) ans;
    }
}