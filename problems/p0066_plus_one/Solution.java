package problems.p0066_plus_one;

import java.util.*;

/**
 * 66. Plus One
 * https://leetcode.com/problems/plus-one/
 *
 * 問題文: problems/p0066_plus_one/README.md（./run.sh 66 show）
 * 実行:   ./run.sh 66
 */
public class Solution {

    public int[] plusOne(int[] digits) {
        // TODO: ここに解答を書く
        return new int[0];
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(Arrays.toString(s.plusOne(new int[]{1, 2, 3})));    // 期待値: [1, 2, 4]
        System.out.println(Arrays.toString(s.plusOne(new int[]{4, 3, 2, 1}))); // 期待値: [4, 3, 2, 2]
        System.out.println(Arrays.toString(s.plusOne(new int[]{9, 9, 9, 9}))); // 期待値: [1, 0, 0, 0, 0]
        System.out.println(Arrays.toString(s.plusOne(new int[]{9})));          // 期待値: [1, 0]
    }
}
