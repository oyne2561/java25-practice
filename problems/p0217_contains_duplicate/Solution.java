package problems.p0217_contains_duplicate;

import java.util.*;

/**
 * 217. Contains Duplicate
 * https://leetcode.com/problems/contains-duplicate/
 *
 * 問題文: problems/p0217_contains_duplicate/README.md（./run.sh 217 show）
 * 実行:   ./run.sh 217
 */
public class Solution {

    public boolean containsDuplicate(int[] nums) {
        // TODO: ここに解答を書く
        return false;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.containsDuplicate(new int[]{1, 2, 3, 1}));                   // 期待値: true
        System.out.println(s.containsDuplicate(new int[]{1, 2, 3, 4}));                   // 期待値: false
        System.out.println(s.containsDuplicate(new int[]{1, 1, 1, 3, 3, 4, 3, 2, 4, 2})); // 期待値: true
    }
}
