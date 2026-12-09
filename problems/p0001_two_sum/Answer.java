package problems.p0001_two_sum;

import java.util.*;

/**
 * 1. Two Sum の解答
 * 解説: problems/p0001_two_sum/explanation.md（./run.sh 1 e）
 * 実行: ./run.sh 1 a
 */
public class Answer {

    /**
     * 愚直解: すべてのペア (i, j) を試す。
     * 時間 O(n^2) / 空間 O(1)
     */
    public int[] bruteForce(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[0];
    }

    /**
     * 最適解: 「これまでに見た値 → 添字」を HashMap に覚えながら1回だけ走査する。
     * 時間 O(n) / 空間 O(n)
     */
    public int[] optimal(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i];
            Integer j = seen.get(need);
            if (j != null) {
                return new int[]{j, i};
            }
            seen.put(nums[i], i);
        }
        return new int[0];
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解） ---");
        System.out.println(Arrays.toString(a.bruteForce(new int[]{2, 7, 11, 15}, 9))); // 期待値: [0, 1]
        System.out.println(Arrays.toString(a.bruteForce(new int[]{3, 2, 4}, 6)));      // 期待値: [1, 2]
        System.out.println(Arrays.toString(a.bruteForce(new int[]{3, 3}, 6)));         // 期待値: [0, 1]

        System.out.println("--- optimal（最適解） ---");
        System.out.println(Arrays.toString(a.optimal(new int[]{2, 7, 11, 15}, 9))); // 期待値: [0, 1]
        System.out.println(Arrays.toString(a.optimal(new int[]{3, 2, 4}, 6)));      // 期待値: [1, 2]
        System.out.println(Arrays.toString(a.optimal(new int[]{3, 3}, 6)));         // 期待値: [0, 1]
    }
}
