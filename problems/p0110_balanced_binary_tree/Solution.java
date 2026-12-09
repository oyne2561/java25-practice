package problems.p0110_balanced_binary_tree;

import java.util.*;
import common.TreeNode;

/**
 * 110. Balanced Binary Tree
 * https://leetcode.com/problems/balanced-binary-tree/
 *
 * 問題文: problems/p0110_balanced_binary_tree/README.md（./run.sh 110 show）
 * 実行:   ./run.sh 110
 */
public class Solution {

    public boolean isBalanced(TreeNode root) {
        // TODO: ここに解答を書く
        return false;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.isBalanced(TreeNode.of(3, 9, 20, null, null, 15, 7)));          // 期待値: true
        System.out.println(s.isBalanced(TreeNode.of(1, 2, 2, 3, 3, null, null, 4, 4)));      // 期待値: false
        System.out.println(s.isBalanced(TreeNode.of()));                                     // 期待値: true
    }
}
