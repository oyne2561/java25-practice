package problems.p0121_best_time_to_buy_and_sell_stock;

import java.util.*;

/**
 * 121. Best Time to Buy and Sell Stock の解答
 * 解説: problems/p0121_best_time_to_buy_and_sell_stock/explanation.md（./run.sh 121 e）
 * 実行: ./run.sh 121 a
 */
public class Answer {

    /**
     * 愚直解: 買う日 i と売る日 j（i < j）のすべての組を試す。
     * 時間 O(n^2) / 空間 O(1)
     */
    public int bruteForce(int[] prices) {
        int best = 0;
        for (int i = 0; i < prices.length; i++) {
            for (int j = i + 1; j < prices.length; j++) {
                best = Math.max(best, prices[j] - prices[i]);
            }
        }
        return best;
    }

    /**
     * 最適解: 左から見ながら「これまでの最安値」を覚えておき、今日売ったときの利益を計算する。
     * 時間 O(n) / 空間 O(1)
     */
    public int optimal(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int best = 0;
        for (int price : prices) {
            minPrice = Math.min(minPrice, price);      // 今日までに買えた最安値
            best = Math.max(best, price - minPrice);   // 今日売った場合の利益
        }
        return best;
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解） ---");
        System.out.println(a.bruteForce(new int[]{7, 1, 5, 3, 6, 4})); // 期待値: 5
        System.out.println(a.bruteForce(new int[]{7, 6, 4, 3, 1}));    // 期待値: 0

        System.out.println("--- optimal（最適解） ---");
        System.out.println(a.optimal(new int[]{7, 1, 5, 3, 6, 4})); // 期待値: 5
        System.out.println(a.optimal(new int[]{7, 6, 4, 3, 1}));    // 期待値: 0
    }
}
