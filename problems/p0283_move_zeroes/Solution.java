package problems.p0283_move_zeroes;

import java.util.*;

/**
 * 283. Move Zeroes
 * https://leetcode.com/problems/move-zeroes/
 *
 * 問題文: problems/p0283_move_zeroes/README.md（./run.sh 283 show）
 * 実行:   ./run.sh 283
 */
public class Solution {

    public void moveZeroes(int[] nums) {
        // TODO: ここに解答を書く
    }

    public static void main(String[] args) {
        Solution s = new Solution();

        int[] nums1 = {0, 1, 0, 3, 12};
        s.moveZeroes(nums1);
        System.out.println(Arrays.toString(nums1)); // 期待値: [1, 3, 12, 0, 0]

        int[] nums2 = {0};
        s.moveZeroes(nums2);
        System.out.println(Arrays.toString(nums2)); // 期待値: [0]
    }
}
