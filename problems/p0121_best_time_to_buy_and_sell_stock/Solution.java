package problems.p0121_best_time_to_buy_and_sell_stock;

import java.util.*;

/**
 * 121. Best Time to Buy and Sell Stock
 * https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
 *
 * 問題文: problems/p0121_best_time_to_buy_and_sell_stock/README.md（./run.sh 121 show）
 * 実行:   ./run.sh 121
 */
public class Solution {

    public int maxProfit(int[] prices) {
        // TODO: ここに解答を書く
        return 0;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.maxProfit(new int[]{7, 1, 5, 3, 6, 4})); // 期待値: 5
        System.out.println(s.maxProfit(new int[]{7, 6, 4, 3, 1}));    // 期待値: 0
    }
}
