package problems.p0217_contains_duplicate;

import java.util.*;

/**
 * 217. Contains Duplicate の解答
 * 解説: problems/p0217_contains_duplicate/explanation.md（./run.sh 217 e）
 * 実行: ./run.sh 217 a
 */
public class Answer {

    /**
     * 愚直解: すべてのペア (i, j) を比べる。
     * 時間 O(n^2) / 空間 O(1)
     */
    public boolean bruteForce(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * ソート解: ソートすると同じ値が隣に並ぶので、隣同士だけ比べればよい（nums を書き換える）。
     * 時間 O(n log n) / 空間 O(log n)（ソート内部で使う分）
     */
    public boolean sorting(int[] nums) {
        Arrays.sort(nums);
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1]) {
                return true;
            }
        }
        return false;
    }

    /**
     * 最適解: これまでに見た値を HashSet に入れ、すでにあれば重複。
     * 時間 O(n) / 空間 O(n)
     */
    public boolean optimal(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int x : nums) {
            if (!seen.add(x)) { // add は「すでにあった」とき false を返す
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解） ---");
        System.out.println(a.bruteForce(new int[]{1, 2, 3, 1}));                   // 期待値: true
        System.out.println(a.bruteForce(new int[]{1, 2, 3, 4}));                   // 期待値: false
        System.out.println(a.bruteForce(new int[]{1, 1, 1, 3, 3, 4, 3, 2, 4, 2})); // 期待値: true

        System.out.println("--- sorting（ソートして隣を比べる） ---");
        System.out.println(a.sorting(new int[]{1, 2, 3, 1}));                   // 期待値: true
        System.out.println(a.sorting(new int[]{1, 2, 3, 4}));                   // 期待値: false
        System.out.println(a.sorting(new int[]{1, 1, 1, 3, 3, 4, 3, 2, 4, 2})); // 期待値: true

        System.out.println("--- optimal（最適解） ---");
        System.out.println(a.optimal(new int[]{1, 2, 3, 1}));                   // 期待値: true
        System.out.println(a.optimal(new int[]{1, 2, 3, 4}));                   // 期待値: false
        System.out.println(a.optimal(new int[]{1, 1, 1, 3, 3, 4, 3, 2, 4, 2})); // 期待値: true
    }
}
