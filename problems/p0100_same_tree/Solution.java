package problems.p0100_same_tree;

import java.util.*;
import common.TreeNode;

/**
 * 100. Same Tree
 * https://leetcode.com/problems/same-tree/
 *
 * 問題文: problems/p0100_same_tree/README.md（./run.sh 100 show）
 * 実行:   ./run.sh 100
 */
public class Solution {

    public boolean isSameTree(TreeNode p, TreeNode q) {
        // TODO: ここに解答を書く
        return false;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.isSameTree(TreeNode.of(1, 2, 3), TreeNode.of(1, 2, 3)));       // 期待値: true
        System.out.println(s.isSameTree(TreeNode.of(1, 2), TreeNode.of(1, null, 2)));       // 期待値: false
        System.out.println(s.isSameTree(TreeNode.of(1, 2, 1), TreeNode.of(1, 1, 2)));       // 期待値: false
    }
}
