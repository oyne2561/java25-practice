package problems.p0226_invert_binary_tree;

import java.util.*;
import common.TreeNode;

/**
 * 226. Invert Binary Tree
 * https://leetcode.com/problems/invert-binary-tree/
 *
 * 問題文: problems/p0226_invert_binary_tree/README.md（./run.sh 226 show）
 * 実行:   ./run.sh 226
 */
public class Solution {

    public TreeNode invertTree(TreeNode root) {
        // TODO: ここに解答を書く
        return null;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(TreeNode.toString(s.invertTree(TreeNode.of(4, 2, 7, 1, 3, 6, 9))));  // 期待値: [4, 7, 2, 9, 6, 3, 1]
        System.out.println(TreeNode.toString(s.invertTree(TreeNode.of(2, 1, 3))));              // 期待値: [2, 3, 1]
        System.out.println(TreeNode.toString(s.invertTree(TreeNode.of())));                     // 期待値: []
    }
}
