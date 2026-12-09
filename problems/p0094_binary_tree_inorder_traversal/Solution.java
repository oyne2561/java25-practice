package problems.p0094_binary_tree_inorder_traversal;

import java.util.*;
import common.TreeNode;

/**
 * 94. Binary Tree Inorder Traversal
 * https://leetcode.com/problems/binary-tree-inorder-traversal/
 *
 * 問題文: problems/p0094_binary_tree_inorder_traversal/README.md（./run.sh 94 show）
 * 実行:   ./run.sh 94
 */
public class Solution {

    public List<Integer> inorderTraversal(TreeNode root) {
        // TODO: ここに解答を書く
        return new ArrayList<>();
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.inorderTraversal(TreeNode.of(1, null, 2, 3)));                                  // 期待値: [1, 3, 2]
        System.out.println(s.inorderTraversal(TreeNode.of(1, 2, 3, 4, 5, null, 8, null, null, 6, 7, 9)));   // 期待値: [4, 2, 6, 5, 7, 1, 3, 9, 8]
        System.out.println(s.inorderTraversal(TreeNode.of()));                                               // 期待値: []
        System.out.println(s.inorderTraversal(TreeNode.of(1)));                                              // 期待値: [1]
    }
}
