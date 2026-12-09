package problems.p0027_remove_element;

import java.util.*;

/**
 * 27. Remove Element
 * https://leetcode.com/problems/remove-element/
 *
 * 問題文: problems/p0027_remove_element/README.md（./run.sh 27 show）
 * 実行:   ./run.sh 27
 */
public class Solution {

    public int removeElement(int[] nums, int val) {
        // TODO: ここに解答を書く
        return 0;
    }

    /** 返り値 k と nums の先頭 k 要素を「k = 2, nums = [2, 2]」の形にする（表示用） */
    private static String format(int k, int[] nums) {
        return "k = " + k + ", nums = " + Arrays.toString(Arrays.copyOf(nums, k));
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[] nums1 = {3, 2, 2, 3};
        System.out.println(format(s.removeElement(nums1, 3), nums1)); // 期待値: k = 2, nums = [2, 2]
        int[] nums2 = {0, 1, 2, 2, 3, 0, 4, 2};
        System.out.println(format(s.removeElement(nums2, 2), nums2)); // 期待値: k = 5, nums = 0, 0, 1, 3, 4 を含む5個（順不同）
    }
}
