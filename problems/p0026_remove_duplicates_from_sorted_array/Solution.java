package problems.p0026_remove_duplicates_from_sorted_array;

import java.util.*;

/**
 * 26. Remove Duplicates from Sorted Array
 * https://leetcode.com/problems/remove-duplicates-from-sorted-array/
 *
 * 問題文: problems/p0026_remove_duplicates_from_sorted_array/README.md（./run.sh 26 show）
 * 実行:   ./run.sh 26
 */
public class Solution {

    public int removeDuplicates(int[] nums) {
        // TODO: ここに解答を書く
        return 0;
    }

    /** 返り値 k と nums の先頭 k 要素を「k = 2, nums = [1, 2]」の形にする（表示用） */
    private static String format(int k, int[] nums) {
        return "k = " + k + ", nums = " + Arrays.toString(Arrays.copyOf(nums, k));
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[] nums1 = {1, 1, 2};
        System.out.println(format(s.removeDuplicates(nums1), nums1)); // 期待値: k = 2, nums = [1, 2]
        int[] nums2 = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        System.out.println(format(s.removeDuplicates(nums2), nums2)); // 期待値: k = 5, nums = [0, 1, 2, 3, 4]
    }
}
