package problems.p0112_path_sum;

import java.util.*;
import common.TreeNode;

/**
 * 112. Path Sum
 * https://leetcode.com/problems/path-sum/
 *
 * 問題文: problems/p0112_path_sum/README.md（./run.sh 112 show）
 * 実行:   ./run.sh 112
 */
public class Solution {

    public boolean hasPathSum(TreeNode root, int targetSum) {
        // TODO: ここに解答を書く
        return false;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.hasPathSum(TreeNode.of(5, 4, 8, 11, null, 13, 4, 7, 2, null, null, null, 1), 22));  // 期待値: true
        System.out.println(s.hasPathSum(TreeNode.of(1, 2, 3), 5));                                              // 期待値: false
        System.out.println(s.hasPathSum(TreeNode.of(), 0));                                                     // 期待値: false
    }
}
