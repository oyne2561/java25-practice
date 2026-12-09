package problems.p0268_missing_number;

import java.util.*;

/**
 * 268. Missing Number
 * https://leetcode.com/problems/missing-number/
 *
 * 問題文: problems/p0268_missing_number/README.md（./run.sh 268 show）
 * 実行:   ./run.sh 268
 */
public class Solution {

    public int missingNumber(int[] nums) {
        // TODO: ここに解答を書く
        return 0;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.missingNumber(new int[]{3, 0, 1}));                   // 期待値: 2
        System.out.println(s.missingNumber(new int[]{0, 1}));                      // 期待値: 2
        System.out.println(s.missingNumber(new int[]{9, 6, 4, 2, 3, 5, 7, 0, 1})); // 期待値: 8
    }
}
