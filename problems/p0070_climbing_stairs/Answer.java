package problems.p0070_climbing_stairs;

import java.util.*;

/**
 * 70. Climbing Stairs の解答
 * 解説: problems/p0070_climbing_stairs/explanation.md（./run.sh 70 e）
 * 実行: ./run.sh 70 a
 */
public class Answer {

    /**
     * 愚直解: ways(n) = ways(n-1) + ways(n-2) をそのまま再帰で計算する。
     * 時間 O(2^n) / 空間 O(n)（再帰の深さ）
     */
    public int bruteForce(int n) {
        if (n <= 2) {
            return n;
        }
        return bruteForce(n - 1) + bruteForce(n - 2);
    }

    /**
     * メモ化再帰: 一度計算した ways(i) を配列に覚えておき、同じ計算を繰り返さない。
     * 時間 O(n) / 空間 O(n)
     */
    public int memoization(int n) {
        return ways(n, new int[n + 1]);
    }

    private int ways(int i, int[] memo) {
        if (i <= 2) {
            return i;
        }
        if (memo[i] != 0) {
            return memo[i];
        }
        memo[i] = ways(i - 1, memo) + ways(i - 2, memo);
        return memo[i];
    }

    /**
     * 最適解: 下から順に計算し、直前の2つの値だけを変数で持つ（ボトムアップ DP）。
     * 時間 O(n) / 空間 O(1)
     */
    public int optimal(int n) {
        if (n <= 2) {
            return n;
        }
        int prev2 = 1; // ways(1)
        int prev1 = 2; // ways(2)
        for (int i = 3; i <= n; i++) {
            int cur = prev1 + prev2;
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        // 単純再帰は指数時間なので小さい n だけで試す（n = 45 だと数秒かかる）
        System.out.println("--- bruteForce（愚直解: 単純再帰） ---");
        System.out.println(a.bruteForce(2)); // 期待値: 2
        System.out.println(a.bruteForce(3)); // 期待値: 3

        System.out.println("--- memoization（メモ化再帰） ---");
        System.out.println(a.memoization(2));  // 期待値: 2
        System.out.println(a.memoization(3));  // 期待値: 3
        System.out.println(a.memoization(45)); // 期待値: 1836311903

        System.out.println("--- optimal（最適解: ボトムアップ O(1) 空間） ---");
        System.out.println(a.optimal(2));  // 期待値: 2
        System.out.println(a.optimal(3));  // 期待値: 3
        System.out.println(a.optimal(45)); // 期待値: 1836311903
    }
}
