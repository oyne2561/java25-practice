package problems.p0108_convert_sorted_array_to_binary_search_tree;

import java.util.*;
import common.TreeNode;

/**
 * 108. Convert Sorted Array to Binary Search Tree
 * https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/
 *
 * 問題文: problems/p0108_convert_sorted_array_to_binary_search_tree/README.md（./run.sh 108 show）
 * 実行:   ./run.sh 108
 *
 * 答えは複数ありうる。期待値と別の形でも、高さバランスの取れた BST なら正解。
 */
public class Solution {

    public TreeNode sortedArrayToBST(int[] nums) {
        // TODO: ここに解答を書く
        return null;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(TreeNode.toString(s.sortedArrayToBST(new int[]{-10, -3, 0, 5, 9})));  // 期待値: [0, -3, 9, -10, null, 5]（別の形でも高さバランスの取れた BST なら正解）
        System.out.println(TreeNode.toString(s.sortedArrayToBST(new int[]{1, 3})));              // 期待値: [3, 1]（別の形でも高さバランスの取れた BST なら正解）
    }
}
