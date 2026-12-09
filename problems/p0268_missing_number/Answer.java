package problems.p0268_missing_number;

import java.util.*;

/**
 * 268. Missing Number の解答
 * 解説: problems/p0268_missing_number/explanation.md（./run.sh 268 e）
 * 実行: ./run.sh 268 a
 */
public class Answer {

    /**
     * 愚直解: 0 から n までの各数について、配列の中にあるかを全部見て探す。
     * 時間 O(n^2) / 空間 O(1)
     */
    public int bruteForce(int[] nums) {
        int n = nums.length;
        for (int x = 0; x <= n; x++) {
            boolean found = false;
            for (int y : nums) {
                if (y == x) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                return x;
            }
        }
        return -1; // 問題の条件上ここには来ない
    }

    /**
     * 最適解: 0 + 1 + ... + n = n(n+1)/2 から配列の合計を引くと、欠けている数が残る。
     * 時間 O(n) / 空間 O(1)
     */
    public int optimal(int[] nums) {
        int n = nums.length;
        int expected = n * (n + 1) / 2;
        int actual = 0;
        for (int x : nums) {
            actual += x;
        }
        return expected - actual;
    }

    /**
     * 別解: 0〜n と配列の全要素を XOR する。ペアになった数は打ち消し合い、欠けた数だけ残る。
     * 時間 O(n) / 空間 O(1)
     */
    public int xor(int[] nums) {
        int result = nums.length; // 添字は 0〜n-1 なので n だけ先に入れておく
        for (int i = 0; i < nums.length; i++) {
            result ^= i ^ nums[i];
        }
        return result;
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解） ---");
        System.out.println(a.bruteForce(new int[]{3, 0, 1}));                   // 期待値: 2
        System.out.println(a.bruteForce(new int[]{0, 1}));                      // 期待値: 2
        System.out.println(a.bruteForce(new int[]{9, 6, 4, 2, 3, 5, 7, 0, 1})); // 期待値: 8

        System.out.println("--- optimal（最適解: 合計の差） ---");
        System.out.println(a.optimal(new int[]{3, 0, 1}));                   // 期待値: 2
        System.out.println(a.optimal(new int[]{0, 1}));                      // 期待値: 2
        System.out.println(a.optimal(new int[]{9, 6, 4, 2, 3, 5, 7, 0, 1})); // 期待値: 8

        System.out.println("--- xor（XOR を使う別解） ---");
        System.out.println(a.xor(new int[]{3, 0, 1}));                   // 期待値: 2
        System.out.println(a.xor(new int[]{0, 1}));                      // 期待値: 2
        System.out.println(a.xor(new int[]{9, 6, 4, 2, 3, 5, 7, 0, 1})); // 期待値: 8
    }
}
