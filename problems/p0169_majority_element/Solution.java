package problems.p0169_majority_element;

import java.util.*;

/**
 * 169. Majority Element
 * https://leetcode.com/problems/majority-element/
 *
 * 問題文: problems/p0169_majority_element/README.md（./run.sh 169 show）
 * 実行:   ./run.sh 169
 */
public class Solution {

    public int majorityElement(int[] nums) {
        // TODO: ここに解答を書く
        return 0;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.majorityElement(new int[]{3, 2, 3}));             // 期待値: 3
        System.out.println(s.majorityElement(new int[]{2, 2, 1, 1, 1, 2, 2})); // 期待値: 2
    }
}
