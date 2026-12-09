package problems.p0001_two_sum;

import java.util.*;

/**
 * 1. Two Sum
 * https://leetcode.com/problems/two-sum/
 *
 * 問題文: problems/p0001_two_sum/README.md（./run.sh 1 show）
 * 実行:   ./run.sh 1
 */
public class Solution {

    public int[] twoSum(int[] nums, int target) {
        // TODO: ここに解答を書く
        return new int[0];
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(Arrays.toString(s.twoSum(new int[]{2, 7, 11, 15}, 9))); // 期待値: [0, 1]
        System.out.println(Arrays.toString(s.twoSum(new int[]{3, 2, 4}, 6)));      // 期待値: [1, 2]
        System.out.println(Arrays.toString(s.twoSum(new int[]{3, 3}, 6)));         // 期待値: [0, 1]
    }
}
