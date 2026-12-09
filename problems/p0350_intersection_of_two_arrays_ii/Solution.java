package problems.p0350_intersection_of_two_arrays_ii;

import java.util.*;

/**
 * 350. Intersection of Two Arrays II
 * https://leetcode.com/problems/intersection-of-two-arrays-ii/
 *
 * 問題文: problems/p0350_intersection_of_two_arrays_ii/README.md（./run.sh 350 show）
 * 実行:   ./run.sh 350
 */
public class Solution {

    public int[] intersect(int[] nums1, int[] nums2) {
        // TODO: ここに解答を書く
        return new int[0];
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(Arrays.toString(s.intersect(new int[]{1, 2, 2, 1}, new int[]{2, 2})));       // 期待値: [2, 2]
        System.out.println(Arrays.toString(s.intersect(new int[]{4, 9, 5}, new int[]{9, 4, 9, 8, 4}))); // 期待値: [4, 9]（[9, 4] でも正解）
    }
}
