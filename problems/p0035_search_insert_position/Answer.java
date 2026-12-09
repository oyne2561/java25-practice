package problems.p0035_search_insert_position;

import java.util.*;

/**
 * 35. Search Insert Position の解答
 * 解説: problems/p0035_search_insert_position/explanation.md（./run.sh 35 e）
 * 実行: ./run.sh 35 a
 */
public class Answer {

    /**
     * 愚直解: 左から順に見て、最初に target 以上になった位置を返す。
     * 時間 O(n) / 空間 O(1)
     */
    public int bruteForce(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] >= target) {
                return i;
            }
        }
        return nums.length; // 全部 target より小さければ末尾
    }

    /**
     * 最適解: 二分探索で「target 以上になる最初の位置」を探す。
     * 時間 O(log n) / 空間 O(1)
     */
    public int optimal(int[] nums, int target) {
        int left = 0;
        int right = nums.length; // 答えは [left, right] の範囲のどこか（末尾 n もありうる）
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] < target) {
                left = mid + 1; // mid 以前は全部 target 未満なので答えではない
            } else {
                right = mid;    // mid は答えの候補なので残す
            }
        }
        return left;
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解） ---");
        System.out.println(a.bruteForce(new int[]{1, 3, 5, 6}, 5)); // 期待値: 2
        System.out.println(a.bruteForce(new int[]{1, 3, 5, 6}, 2)); // 期待値: 1
        System.out.println(a.bruteForce(new int[]{1, 3, 5, 6}, 7)); // 期待値: 4

        System.out.println("--- optimal（最適解） ---");
        System.out.println(a.optimal(new int[]{1, 3, 5, 6}, 5)); // 期待値: 2
        System.out.println(a.optimal(new int[]{1, 3, 5, 6}, 2)); // 期待値: 1
        System.out.println(a.optimal(new int[]{1, 3, 5, 6}, 7)); // 期待値: 4
    }
}
