package problems.p0543_diameter_of_binary_tree;

import java.util.*;
import common.TreeNode;

/**
 * 543. Diameter of Binary Tree
 * https://leetcode.com/problems/diameter-of-binary-tree/
 *
 * 問題文: problems/p0543_diameter_of_binary_tree/README.md（./run.sh 543 show）
 * 実行:   ./run.sh 543
 */
public class Solution {

    public int diameterOfBinaryTree(TreeNode root) {
        // TODO: ここに解答を書く
        return 0;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.diameterOfBinaryTree(TreeNode.of(1, 2, 3, 4, 5)));  // 期待値: 3
        System.out.println(s.diameterOfBinaryTree(TreeNode.of(1, 2)));           // 期待値: 1
    }
}
