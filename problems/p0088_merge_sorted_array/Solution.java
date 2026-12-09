package problems.p0088_merge_sorted_array;

import java.util.*;

/**
 * 88. Merge Sorted Array
 * https://leetcode.com/problems/merge-sorted-array/
 *
 * 問題文: problems/p0088_merge_sorted_array/README.md（./run.sh 88 show）
 * 実行:   ./run.sh 88
 */
public class Solution {

    public void merge(int[] nums1, int m, int[] nums2, int n) {
        // TODO: ここに解答を書く
    }

    public static void main(String[] args) {
        Solution s = new Solution();

        int[] a1 = {1, 2, 3, 0, 0, 0};
        s.merge(a1, 3, new int[]{2, 5, 6}, 3);
        System.out.println(Arrays.toString(a1)); // 期待値: [1, 2, 2, 3, 5, 6]

        int[] a2 = {1};
        s.merge(a2, 1, new int[]{}, 0);
        System.out.println(Arrays.toString(a2)); // 期待値: [1]

        int[] a3 = {0};
        s.merge(a3, 0, new int[]{1}, 1);
        System.out.println(Arrays.toString(a3)); // 期待値: [1]
    }
}
