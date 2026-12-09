package problems.p0094_binary_tree_inorder_traversal;

import java.util.*;
import common.TreeNode;

/**
 * 94. Binary Tree Inorder Traversal の解答
 * 解説: problems/p0094_binary_tree_inorder_traversal/explanation.md（./run.sh 94 e）
 * 実行: ./run.sh 94 a
 */
public class Answer {

    /**
     * 愚直解（基本形）: 再帰で「左 → 自分 → 右」の順にたどる。
     * 時間 O(n) / 空間 O(h)（h = 木の高さ。再帰の呼び出しスタック）
     */
    public List<Integer> bruteForce(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        inorder(root, result);
        return result;
    }

    private void inorder(TreeNode node, List<Integer> result) {
        if (node == null) {
            return;
        }
        inorder(node.left, result);
        result.add(node.val);
        inorder(node.right, result);
    }

    /**
     * 最適解（Follow-up）: スタックを自分で持って反復でたどる。
     * 左へ行けるだけ行き、行き止まったらスタックから取り出して記録し、右へ移る。
     * 時間 O(n) / 空間 O(h)（h = 木の高さ。スタック）
     */
    public List<Integer> optimal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode cur = root;
        while (cur != null || !stack.isEmpty()) {
            while (cur != null) {
                stack.push(cur);
                cur = cur.left;
            }
            cur = stack.pop();
            result.add(cur.val);
            cur = cur.right;
        }
        return result;
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解: 再帰） ---");
        System.out.println(a.bruteForce(TreeNode.of(1, null, 2, 3)));                                  // 期待値: [1, 3, 2]
        System.out.println(a.bruteForce(TreeNode.of(1, 2, 3, 4, 5, null, 8, null, null, 6, 7, 9)));   // 期待値: [4, 2, 6, 5, 7, 1, 3, 9, 8]
        System.out.println(a.bruteForce(TreeNode.of()));                                               // 期待値: []
        System.out.println(a.bruteForce(TreeNode.of(1)));                                              // 期待値: [1]

        System.out.println("--- optimal（最適解: スタックで反復） ---");
        System.out.println(a.optimal(TreeNode.of(1, null, 2, 3)));                                  // 期待値: [1, 3, 2]
        System.out.println(a.optimal(TreeNode.of(1, 2, 3, 4, 5, null, 8, null, null, 6, 7, 9)));   // 期待値: [4, 2, 6, 5, 7, 1, 3, 9, 8]
        System.out.println(a.optimal(TreeNode.of()));                                               // 期待値: []
        System.out.println(a.optimal(TreeNode.of(1)));                                              // 期待値: [1]
    }
}
