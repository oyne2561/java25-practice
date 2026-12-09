package problems.p0101_symmetric_tree;

import java.util.*;
import common.TreeNode;

/**
 * 101. Symmetric Tree
 * https://leetcode.com/problems/symmetric-tree/
 *
 * 問題文: problems/p0101_symmetric_tree/README.md（./run.sh 101 show）
 * 実行:   ./run.sh 101
 */
public class Solution {

    public boolean isSymmetric(TreeNode root) {
        // TODO: ここに解答を書く
        return false;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.isSymmetric(TreeNode.of(1, 2, 2, 3, 4, 4, 3)));            // 期待値: true
        System.out.println(s.isSymmetric(TreeNode.of(1, 2, 2, null, 3, null, 3)));      // 期待値: false
    }
}
