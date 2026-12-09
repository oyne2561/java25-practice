package problems.p0100_same_tree;

import java.util.*;
import common.TreeNode;

/**
 * 100. Same Tree の解答
 * 解説: problems/p0100_same_tree/explanation.md（./run.sh 100 e）
 * 実行: ./run.sh 100 a
 */
public class Answer {

    /**
     * 愚直解: 両方の木を null 込みの前順で文字列にしてから比べる。
     * 時間 O(n) / 空間 O(n)（文字列を丸ごと作る）
     */
    public boolean bruteForce(TreeNode p, TreeNode q) {
        return serialize(p).equals(serialize(q));
    }

    private String serialize(TreeNode node) {
        StringBuilder sb = new StringBuilder();
        serialize(node, sb);
        return sb.toString();
    }

    private void serialize(TreeNode node, StringBuilder sb) {
        if (node == null) {
            sb.append("#,");  // null も記録しないと形の違いが区別できない
            return;
        }
        sb.append(node.val).append(',');
        serialize(node.left, sb);
        serialize(node.right, sb);
    }

    /**
     * 最適解: 2つの木を同時に再帰でたどり、違いが見つかった時点で false を返す。
     * 時間 O(n) / 空間 O(h)（h = 木の高さ。再帰の呼び出しスタック）
     */
    public boolean optimal(TreeNode p, TreeNode q) {
        if (p == null && q == null) {
            return true;
        }
        if (p == null || q == null) {
            return false;
        }
        if (p.val != q.val) {
            return false;
        }
        return optimal(p.left, q.left) && optimal(p.right, q.right);
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解: 文字列にして比較） ---");
        System.out.println(a.bruteForce(TreeNode.of(1, 2, 3), TreeNode.of(1, 2, 3)));       // 期待値: true
        System.out.println(a.bruteForce(TreeNode.of(1, 2), TreeNode.of(1, null, 2)));       // 期待値: false
        System.out.println(a.bruteForce(TreeNode.of(1, 2, 1), TreeNode.of(1, 1, 2)));       // 期待値: false

        System.out.println("--- optimal（最適解: 同時に再帰） ---");
        System.out.println(a.optimal(TreeNode.of(1, 2, 3), TreeNode.of(1, 2, 3)));       // 期待値: true
        System.out.println(a.optimal(TreeNode.of(1, 2), TreeNode.of(1, null, 2)));       // 期待値: false
        System.out.println(a.optimal(TreeNode.of(1, 2, 1), TreeNode.of(1, 1, 2)));       // 期待値: false
    }
}
