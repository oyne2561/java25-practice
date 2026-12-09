package problems.p0101_symmetric_tree;

import java.util.*;
import common.TreeNode;

/**
 * 101. Symmetric Tree の解答
 * 解説: problems/p0101_symmetric_tree/explanation.md（./run.sh 101 e）
 * 実行: ./run.sh 101 a
 */
public class Answer {

    /**
     * 愚直解（基本形）: 左の部分木と右の部分木が「鏡写し」かを再帰で調べる。
     * 時間 O(n) / 空間 O(h)（h = 木の高さ。再帰の呼び出しスタック）
     */
    public boolean bruteForce(TreeNode root) {
        return isMirror(root.left, root.right);
    }

    private boolean isMirror(TreeNode a, TreeNode b) {
        if (a == null && b == null) {
            return true;
        }
        if (a == null || b == null) {
            return false;
        }
        if (a.val != b.val) {
            return false;
        }
        // 外側どうし（a.left と b.right）、内側どうし（a.right と b.left）を比べる
        return isMirror(a.left, b.right) && isMirror(a.right, b.left);
    }

    /**
     * 最適解（Follow-up）: 比べるべき2ノードをペアでキューに入れ、反復で調べる。
     * 時間 O(n) / 空間 O(n)（キューには最大で1段ぶんのノードが入る）
     */
    public boolean optimal(TreeNode root) {
        Queue<TreeNode> queue = new LinkedList<>();  // ArrayDeque は null を入れられないので LinkedList
        queue.add(root.left);
        queue.add(root.right);
        while (!queue.isEmpty()) {
            TreeNode a = queue.poll();
            TreeNode b = queue.poll();
            if (a == null && b == null) {
                continue;
            }
            if (a == null || b == null || a.val != b.val) {
                return false;
            }
            queue.add(a.left);
            queue.add(b.right);
            queue.add(a.right);
            queue.add(b.left);
        }
        return true;
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解: 再帰） ---");
        System.out.println(a.bruteForce(TreeNode.of(1, 2, 2, 3, 4, 4, 3)));            // 期待値: true
        System.out.println(a.bruteForce(TreeNode.of(1, 2, 2, null, 3, null, 3)));      // 期待値: false

        System.out.println("--- optimal（最適解: キューで反復） ---");
        System.out.println(a.optimal(TreeNode.of(1, 2, 2, 3, 4, 4, 3)));            // 期待値: true
        System.out.println(a.optimal(TreeNode.of(1, 2, 2, null, 3, null, 3)));      // 期待値: false
    }
}
