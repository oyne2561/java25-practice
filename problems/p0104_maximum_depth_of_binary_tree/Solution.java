package problems.p0104_maximum_depth_of_binary_tree;

import java.util.*;
import common.TreeNode;

/**
 * 104. Maximum Depth of Binary Tree
 * https://leetcode.com/problems/maximum-depth-of-binary-tree/
 *
 * 問題文: problems/p0104_maximum_depth_of_binary_tree/README.md（./run.sh 104 show）
 * 実行:   ./run.sh 104
 */
public class Solution {

    public int maxDepth(TreeNode root) {
        // TODO: ここに解答を書く
        return 0;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.maxDepth(TreeNode.of(3, 9, 20, null, null, 15, 7)));  // 期待値: 3
        System.out.println(s.maxDepth(TreeNode.of(1, null, 2)));                    // 期待値: 2
    }
}
