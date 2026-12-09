package problems.p0104_maximum_depth_of_binary_tree;

import java.util.*;
import common.TreeNode;

/**
 * 104. Maximum Depth of Binary Tree の解答
 * 解説: problems/p0104_maximum_depth_of_binary_tree/explanation.md（./run.sh 104 e）
 * 実行: ./run.sh 104 a
 */
public class Answer {

    /**
     * 愚直解（再帰DFS）: 深さ = 1 + max(左の深さ, 右の深さ)。
     * 時間 O(n) / 空間 O(h)（h = 木の高さ。再帰の呼び出しスタック）
     */
    public int bruteForce(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return 1 + Math.max(bruteForce(root.left), bruteForce(root.right));
    }

    /**
     * 最適解（BFS）: キューで1段ずつ下りていき、段の数を数える。
     * 時間 O(n) / 空間 O(w)（w = 一番広い段のノード数。最悪 約 n/2）
     */
    public int optimal(TreeNode root) {
        if (root == null) {
            return 0;
        }
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        int depth = 0;
        while (!queue.isEmpty()) {
            depth++;
            int size = queue.size();  // いまキューにあるのがちょうど1段ぶん
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
        }
        return depth;
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解: 再帰DFS） ---");
        System.out.println(a.bruteForce(TreeNode.of(3, 9, 20, null, null, 15, 7)));  // 期待値: 3
        System.out.println(a.bruteForce(TreeNode.of(1, null, 2)));                    // 期待値: 2

        System.out.println("--- optimal（最適解: BFS） ---");
        System.out.println(a.optimal(TreeNode.of(3, 9, 20, null, null, 15, 7)));  // 期待値: 3
        System.out.println(a.optimal(TreeNode.of(1, null, 2)));                    // 期待値: 2
    }
}
