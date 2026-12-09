package problems.p0069_sqrtx;

import java.util.*;

/**
 * 69. Sqrt(x) の解答
 * 解説: problems/p0069_sqrtx/explanation.md（./run.sh 69 e）
 * 実行: ./run.sh 69 a
 */
public class Answer {

    /**
     * 愚直解: r = 0, 1, 2, ... と順に試し、r * r が x を超える直前の r を返す。
     * 時間 O(√x) / 空間 O(1)
     */
    public int bruteForce(int x) {
        long r = 0;
        // r * r は int の範囲を超えうるので long で計算する
        while ((r + 1) * (r + 1) <= x) {
            r++;
        }
        return (int) r;
    }

    /**
     * 最適解: 「mid * mid <= x を満たす最大の mid」を二分探索で求める。
     * 時間 O(log x) / 空間 O(1)
     */
    public int optimal(int x) {
        long left = 0;
        long right = x;
        long ans = 0;
        while (left <= right) {
            long mid = left + (right - left) / 2;
            if (mid * mid <= x) {
                ans = mid;       // 条件を満たすので候補として覚え、もっと大きい値を探す
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return (int) ans;
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解: 線形探索） ---");
        System.out.println(a.bruteForce(4)); // 期待値: 2
        System.out.println(a.bruteForce(8)); // 期待値: 2

        System.out.println("--- optimal（最適解: 二分探索） ---");
        System.out.println(a.optimal(4)); // 期待値: 2
        System.out.println(a.optimal(8)); // 期待値: 2
    }
}
