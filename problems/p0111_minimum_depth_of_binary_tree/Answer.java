package problems.p0111_minimum_depth_of_binary_tree;

import java.util.*;
import common.TreeNode;

/**
 * 111. Minimum Depth of Binary Tree の解答
 * 解説: problems/p0111_minimum_depth_of_binary_tree/explanation.md（./run.sh 111 e）
 * 実行: ./run.sh 111 a
 */
public class Answer {

    /**
     * 愚直解（再帰DFS）: すべての葉までの深さを調べ、その最小を返す。
     * 片方の子が null のときは、もう片方だけを見る（null 側は葉ではないので数えない）。
     * 時間 O(n) / 空間 O(h)（h = 木の高さ）
     */
    public int bruteForce(TreeNode root) {
        if (root == null) {
            return 0;
        }
        if (root.left == null) {
            return 1 + bruteForce(root.right);
        }
        if (root.right == null) {
            return 1 + bruteForce(root.left);
        }
        return 1 + Math.min(bruteForce(root.left), bruteForce(root.right));
    }

    /**
     * 最適解（BFS）: 根から1段ずつ調べ、最初に見つかった葉の段数を返す。
     * 時間 O(n)（浅い葉があれば途中で終わる） / 空間 O(w)（w = 一番広い段のノード数）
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
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                if (node.left == null && node.right == null) {
                    return depth;
                }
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
        System.out.println(a.bruteForce(TreeNode.of(3, 9, 20, null, null, 15, 7)));                    // 期待値: 2
        System.out.println(a.bruteForce(TreeNode.of(2, null, 3, null, 4, null, 5, null, 6)));          // 期待値: 5

        System.out.println("--- optimal（最適解: BFS） ---");
        System.out.println(a.optimal(TreeNode.of(3, 9, 20, null, null, 15, 7)));                    // 期待値: 2
        System.out.println(a.optimal(TreeNode.of(2, null, 3, null, 4, null, 5, null, 6)));          // 期待値: 5
    }
}
