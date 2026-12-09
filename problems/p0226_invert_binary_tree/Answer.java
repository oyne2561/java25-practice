package problems.p0226_invert_binary_tree;

import java.util.*;
import common.TreeNode;

/**
 * 226. Invert Binary Tree の解答
 * 解説: problems/p0226_invert_binary_tree/explanation.md（./run.sh 226 e）
 * 実行: ./run.sh 226 a
 */
public class Answer {

    /**
     * 愚直解: 元の木はそのままにして、左右を入れ替えた新しい木を丸ごと作る。
     * 時間 O(n) / 空間 O(n)（新しいノード n 個 + 再帰の深さ O(h)）
     */
    public TreeNode bruteForce(TreeNode root) {
        if (root == null) {
            return null;
        }
        return new TreeNode(root.val, bruteForce(root.right), bruteForce(root.left));
    }

    /**
     * 最適解: 元の木の各ノードで左右の子をその場で入れ替える（再帰）。
     * 時間 O(n) / 空間 O(h)（h = 木の高さ。再帰の呼び出しスタック）
     */
    public TreeNode optimal(TreeNode root) {
        if (root == null) {
            return null;
        }
        TreeNode tmp = root.left;
        root.left = root.right;
        root.right = tmp;
        optimal(root.left);
        optimal(root.right);
        return root;
    }

    /**
     * 別解: キューで1ノードずつ取り出し、その場で左右を入れ替える（BFS の反復）。
     * 時間 O(n) / 空間 O(w)（w = 一番広い段のノード数）
     */
    public TreeNode iterative(TreeNode root) {
        if (root == null) {
            return null;
        }
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            TreeNode tmp = node.left;
            node.left = node.right;
            node.right = tmp;
            if (node.left != null) {
                queue.add(node.left);
            }
            if (node.right != null) {
                queue.add(node.right);
            }
        }
        return root;
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        // optimal と iterative は木を書き換えるので、解法ごとに新しい木を作って渡す
        System.out.println("--- bruteForce（愚直解: 新しい木を作る） ---");
        System.out.println(TreeNode.toString(a.bruteForce(TreeNode.of(4, 2, 7, 1, 3, 6, 9))));  // 期待値: [4, 7, 2, 9, 6, 3, 1]
        System.out.println(TreeNode.toString(a.bruteForce(TreeNode.of(2, 1, 3))));              // 期待値: [2, 3, 1]
        System.out.println(TreeNode.toString(a.bruteForce(TreeNode.of())));                     // 期待値: []

        System.out.println("--- optimal（最適解: その場で入れ替える再帰） ---");
        System.out.println(TreeNode.toString(a.optimal(TreeNode.of(4, 2, 7, 1, 3, 6, 9))));  // 期待値: [4, 7, 2, 9, 6, 3, 1]
        System.out.println(TreeNode.toString(a.optimal(TreeNode.of(2, 1, 3))));              // 期待値: [2, 3, 1]
        System.out.println(TreeNode.toString(a.optimal(TreeNode.of())));                     // 期待値: []

        System.out.println("--- iterative（別解: キューで反復） ---");
        System.out.println(TreeNode.toString(a.iterative(TreeNode.of(4, 2, 7, 1, 3, 6, 9))));  // 期待値: [4, 7, 2, 9, 6, 3, 1]
        System.out.println(TreeNode.toString(a.iterative(TreeNode.of(2, 1, 3))));              // 期待値: [2, 3, 1]
        System.out.println(TreeNode.toString(a.iterative(TreeNode.of())));                     // 期待値: []
    }
}
