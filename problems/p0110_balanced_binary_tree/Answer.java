package problems.p0110_balanced_binary_tree;

import java.util.*;
import common.TreeNode;

/**
 * 110. Balanced Binary Tree の解答
 * 解説: problems/p0110_balanced_binary_tree/explanation.md（./run.sh 110 e）
 * 実行: ./run.sh 110 a
 */
public class Answer {

    /**
     * 愚直解: 各ノードで左右の高さをその都度計算し直して比べ、子にも同じ判定を再帰する。
     * 時間 O(n^2)（上限。バランスの取れた木なら O(n log n)） / 空間 O(h)（h = 木の高さ）
     */
    public boolean bruteForce(TreeNode root) {
        if (root == null) {
            return true;
        }
        if (Math.abs(height(root.left) - height(root.right)) > 1) {
            return false;
        }
        return bruteForce(root.left) && bruteForce(root.right);
    }

    private int height(TreeNode node) {
        if (node == null) {
            return 0;
        }
        return 1 + Math.max(height(node.left), height(node.right));
    }

    /**
     * 最適解: 下から高さを返しながら判定する。バランスが崩れていたら高さの代わりに -1 を返す。
     * 時間 O(n) / 空間 O(h)（h = 木の高さ）
     */
    public boolean optimal(TreeNode root) {
        return checkHeight(root) != -1;
    }

    private int checkHeight(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int left = checkHeight(node.left);
        if (left == -1) {
            return -1;
        }
        int right = checkHeight(node.right);
        if (right == -1) {
            return -1;
        }
        if (Math.abs(left - right) > 1) {
            return -1;
        }
        return 1 + Math.max(left, right);
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解: 毎回高さを計算） ---");
        System.out.println(a.bruteForce(TreeNode.of(3, 9, 20, null, null, 15, 7)));          // 期待値: true
        System.out.println(a.bruteForce(TreeNode.of(1, 2, 2, 3, 3, null, null, 4, 4)));      // 期待値: false
        System.out.println(a.bruteForce(TreeNode.of()));                                     // 期待値: true

        System.out.println("--- optimal（最適解: 高さを返しながら判定） ---");
        System.out.println(a.optimal(TreeNode.of(3, 9, 20, null, null, 15, 7)));          // 期待値: true
        System.out.println(a.optimal(TreeNode.of(1, 2, 2, 3, 3, null, null, 4, 4)));      // 期待値: false
        System.out.println(a.optimal(TreeNode.of()));                                     // 期待値: true
    }
}
