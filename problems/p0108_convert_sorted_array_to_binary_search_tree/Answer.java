package problems.p0108_convert_sorted_array_to_binary_search_tree;

import java.util.*;
import common.TreeNode;

/**
 * 108. Convert Sorted Array to Binary Search Tree の解答
 * 解説: problems/p0108_convert_sorted_array_to_binary_search_tree/explanation.md（./run.sh 108 e）
 * 実行: ./run.sh 108 a
 *
 * 答えは複数ありうる。期待値と別の形でも、高さバランスの取れた BST なら正解。
 * ここでは真ん中が2つあるときは右側を根にするので、LeetCode の出力例と同じ形になる。
 */
public class Answer {

    /**
     * 愚直解: 真ん中を根にし、左半分・右半分を毎回新しい配列にコピーして再帰する。
     * 時間 O(n log n) / 空間 O(n)（出力の木を除く。コピーの合計は O(n log n) ぶん確保される）
     */
    public TreeNode bruteForce(int[] nums) {
        if (nums.length == 0) {
            return null;
        }
        int mid = nums.length / 2;
        TreeNode node = new TreeNode(nums[mid]);
        node.left = bruteForce(Arrays.copyOfRange(nums, 0, mid));
        node.right = bruteForce(Arrays.copyOfRange(nums, mid + 1, nums.length));
        return node;
    }

    /**
     * 最適解: 配列はコピーせず、添字の範囲 [lo, hi] だけを渡して再帰する。
     * 時間 O(n) / 空間 O(log n)（出力の木を除く。再帰の深さ）
     */
    public TreeNode optimal(int[] nums) {
        return build(nums, 0, nums.length - 1);
    }

    private TreeNode build(int[] nums, int lo, int hi) {
        if (lo > hi) {
            return null;
        }
        int mid = lo + (hi - lo + 1) / 2;
        TreeNode node = new TreeNode(nums[mid]);
        node.left = build(nums, lo, mid - 1);
        node.right = build(nums, mid + 1, hi);
        return node;
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解: 毎回配列をコピー） ---");
        System.out.println(TreeNode.toString(a.bruteForce(new int[]{-10, -3, 0, 5, 9})));  // 期待値: [0, -3, 9, -10, null, 5]（別の形でも高さバランスの取れた BST なら正解）
        System.out.println(TreeNode.toString(a.bruteForce(new int[]{1, 3})));              // 期待値: [3, 1]（別の形でも高さバランスの取れた BST なら正解）

        System.out.println("--- optimal（最適解: 添字の範囲を渡す） ---");
        System.out.println(TreeNode.toString(a.optimal(new int[]{-10, -3, 0, 5, 9})));  // 期待値: [0, -3, 9, -10, null, 5]（別の形でも高さバランスの取れた BST なら正解）
        System.out.println(TreeNode.toString(a.optimal(new int[]{1, 3})));              // 期待値: [3, 1]（別の形でも高さバランスの取れた BST なら正解）
    }
}
