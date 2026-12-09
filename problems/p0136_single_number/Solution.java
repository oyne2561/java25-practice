package problems.p0136_single_number;

import java.util.*;

/**
 * 136. Single Number
 * https://leetcode.com/problems/single-number/
 *
 * 問題文: problems/p0136_single_number/README.md（./run.sh 136 show）
 * 実行:   ./run.sh 136
 */
public class Solution {

    public int singleNumber(int[] nums) {
        // TODO: ここに解答を書く
        return 0;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.singleNumber(new int[]{2, 2, 1}));       // 期待値: 1
        System.out.println(s.singleNumber(new int[]{4, 1, 2, 1, 2})); // 期待値: 4
        System.out.println(s.singleNumber(new int[]{1}));             // 期待値: 1
    }
}
