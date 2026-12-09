package problems.p0111_minimum_depth_of_binary_tree;

import java.util.*;
import common.TreeNode;

/**
 * 111. Minimum Depth of Binary Tree
 * https://leetcode.com/problems/minimum-depth-of-binary-tree/
 *
 * 問題文: problems/p0111_minimum_depth_of_binary_tree/README.md（./run.sh 111 show）
 * 実行:   ./run.sh 111
 */
public class Solution {

    public int minDepth(TreeNode root) {
        // TODO: ここに解答を書く
        return 0;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.minDepth(TreeNode.of(3, 9, 20, null, null, 15, 7)));                    // 期待値: 2
        System.out.println(s.minDepth(TreeNode.of(2, null, 3, null, 4, null, 5, null, 6)));          // 期待値: 5
    }
}
