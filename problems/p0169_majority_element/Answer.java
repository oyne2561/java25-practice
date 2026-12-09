package problems.p0169_majority_element;

import java.util.*;

/**
 * 169. Majority Element の解答
 * 解説: problems/p0169_majority_element/explanation.md（./run.sh 169 e）
 * 実行: ./run.sh 169 a
 */
public class Answer {

    /**
     * 愚直解: 各要素について配列全体での出現回数を数え、n / 2 より多ければ返す。
     * 時間 O(n^2) / 空間 O(1)
     */
    public int bruteForce(int[] nums) {
        int n = nums.length;
        for (int x : nums) {
            int count = 0;
            for (int y : nums) {
                if (x == y) {
                    count++;
                }
            }
            if (count > n / 2) {
                return x;
            }
        }
        return 0; // 問題の条件上ここには来ない
    }

    /**
     * HashMap 解: 「値 → 出現回数」を数え、n / 2 を超えた時点で返す。
     * 時間 O(n) / 空間 O(n)
     */
    public int hashMap(int[] nums) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int x : nums) {
            int c = count.merge(x, 1, Integer::sum); // x の回数を +1 して新しい回数を受け取る
            if (c > nums.length / 2) {
                return x;
            }
        }
        return 0; // 問題の条件上ここには来ない
    }

    /**
     * 最適解: ボイヤー・ムーアの多数決アルゴリズム。
     * 候補と票数を持ち、同じ値なら +1、違う値なら -1。票数 0 になったら候補を入れ替える。
     * 時間 O(n) / 空間 O(1)
     */
    public int optimal(int[] nums) {
        int candidate = 0;
        int count = 0;
        for (int x : nums) {
            if (count == 0) {
                candidate = x;
            }
            count += (x == candidate) ? 1 : -1;
        }
        return candidate;
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解） ---");
        System.out.println(a.bruteForce(new int[]{3, 2, 3}));             // 期待値: 3
        System.out.println(a.bruteForce(new int[]{2, 2, 1, 1, 1, 2, 2})); // 期待値: 2

        System.out.println("--- hashMap（HashMap で数える） ---");
        System.out.println(a.hashMap(new int[]{3, 2, 3}));             // 期待値: 3
        System.out.println(a.hashMap(new int[]{2, 2, 1, 1, 1, 2, 2})); // 期待値: 2

        System.out.println("--- optimal（最適解: ボイヤー・ムーア） ---");
        System.out.println(a.optimal(new int[]{3, 2, 3}));             // 期待値: 3
        System.out.println(a.optimal(new int[]{2, 2, 1, 1, 1, 2, 2})); // 期待値: 2
    }
}
