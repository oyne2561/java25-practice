package problems.p0136_single_number;

import java.util.*;

/**
 * 136. Single Number の解答
 * 解説: problems/p0136_single_number/explanation.md（./run.sh 136 e）
 * 実行: ./run.sh 136 a
 */
public class Answer {

    /**
     * 愚直解: 各要素について、配列全体での出現回数を数え、1回のものを返す。
     * 時間 O(n^2) / 空間 O(1)
     */
    public int bruteForce(int[] nums) {
        for (int x : nums) {
            int count = 0;
            for (int y : nums) {
                if (x == y) {
                    count++;
                }
            }
            if (count == 1) {
                return x;
            }
        }
        return 0; // 問題の条件上ここには来ない
    }

    /**
     * HashSet 解: 初めて見たら追加、2回目なら削除。最後に残った1つが答え。
     * 時間 O(n) / 空間 O(n)
     */
    public int hashSet(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int x : nums) {
            if (!set.add(x)) { // add は「すでにあった」とき false を返す
                set.remove(x);
            }
        }
        return set.iterator().next();
    }

    /**
     * 最適解: 全要素の XOR を取る。x ^ x = 0、x ^ 0 = x なので、ペアは打ち消し合い1つだけ残る。
     * 時間 O(n) / 空間 O(1)
     */
    public int optimal(int[] nums) {
        int result = 0;
        for (int x : nums) {
            result ^= x;
        }
        return result;
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解） ---");
        System.out.println(a.bruteForce(new int[]{2, 2, 1}));       // 期待値: 1
        System.out.println(a.bruteForce(new int[]{4, 1, 2, 1, 2})); // 期待値: 4
        System.out.println(a.bruteForce(new int[]{1}));             // 期待値: 1

        System.out.println("--- hashSet（HashSet で数える） ---");
        System.out.println(a.hashSet(new int[]{2, 2, 1}));       // 期待値: 1
        System.out.println(a.hashSet(new int[]{4, 1, 2, 1, 2})); // 期待値: 4
        System.out.println(a.hashSet(new int[]{1}));             // 期待値: 1

        System.out.println("--- optimal（最適解: XOR） ---");
        System.out.println(a.optimal(new int[]{2, 2, 1}));       // 期待値: 1
        System.out.println(a.optimal(new int[]{4, 1, 2, 1, 2})); // 期待値: 4
        System.out.println(a.optimal(new int[]{1}));             // 期待値: 1
    }
}
