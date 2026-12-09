package problems.p0543_diameter_of_binary_tree;

import java.util.*;
import common.TreeNode;

/**
 * 543. Diameter of Binary Tree の解答
 * 解説: problems/p0543_diameter_of_binary_tree/explanation.md（./run.sh 543 e）
 * 実行: ./run.sh 543 a
 */
public class Answer {

    /**
     * 愚直解: 各ノードについて「そのノードを折り返し点とする最長の道 = 左の高さ + 右の高さ」を
     * 毎回高さを計算し直して求め、全ノードでの最大を取る。
     * 時間 O(n^2)（偏った木のとき） / 空間 O(h)（h = 木の高さ）
     */
    public int bruteForce(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int throughRoot = height(root.left) + height(root.right);
        return Math.max(throughRoot, Math.max(bruteForce(root.left), bruteForce(root.right)));
    }

    /** 部分木の高さ（一番深い葉までのノード数。空の木は 0）。 */
    private int height(TreeNode node) {
        if (node == null) {
            return 0;
        }
        return 1 + Math.max(height(node.left), height(node.right));
    }

    private int best;

    /**
     * 最適解: 1回の DFS で高さを返しながら、各ノードでの「左の高さ + 右の高さ」の最大を記録する。
     * 時間 O(n) / 空間 O(h)（h = 木の高さ）
     */
    public int optimal(TreeNode root) {
        best = 0;
        depth(root);
        return best;
    }

    private int depth(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int left = depth(node.left);
        int right = depth(node.right);
        best = Math.max(best, left + right);  // このノードを折り返し点とする道の長さ（辺の数）
        return 1 + Math.max(left, right);
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解: 各ノードで高さを計算し直す） ---");
        System.out.println(a.bruteForce(TreeNode.of(1, 2, 3, 4, 5)));  // 期待値: 3
        System.out.println(a.bruteForce(TreeNode.of(1, 2)));           // 期待値: 1

        System.out.println("--- optimal（最適解: 1回の DFS） ---");
        System.out.println(a.optimal(TreeNode.of(1, 2, 3, 4, 5)));  // 期待値: 3
        System.out.println(a.optimal(TreeNode.of(1, 2)));           // 期待値: 1
    }
}
