package problems.p0112_path_sum;

import java.util.*;
import common.TreeNode;

/**
 * 112. Path Sum の解答
 * 解説: problems/p0112_path_sum/explanation.md（./run.sh 112 e）
 * 実行: ./run.sh 112 a
 */
public class Answer {

    /**
     * 愚直解: 根から葉までの道をすべてリストとして集め、あとから1本ずつ合計を計算する。
     * 時間 O(n * h) / 空間 O(n * h)（h = 木の高さ。葉の数 × 道の長さぶんのコピー）
     */
    public boolean bruteForce(TreeNode root, int targetSum) {
        List<List<Integer>> paths = new ArrayList<>();
        collectPaths(root, new ArrayList<>(), paths);
        for (List<Integer> path : paths) {
            int sum = 0;
            for (int v : path) {
                sum += v;
            }
            if (sum == targetSum) {
                return true;
            }
        }
        return false;
    }

    private void collectPaths(TreeNode node, List<Integer> path, List<List<Integer>> paths) {
        if (node == null) {
            return;
        }
        path.add(node.val);
        if (node.left == null && node.right == null) {
            paths.add(new ArrayList<>(path));  // 葉に着いたら今の道をコピーして保存
        } else {
            collectPaths(node.left, path, paths);
            collectPaths(node.right, path, paths);
        }
        path.remove(path.size() - 1);  // 戻るときに自分を道から外す
    }

    /**
     * 最適解: 下りながら targetSum から値を引いていき、葉で残りが 0 になるかを見る。
     * 時間 O(n) / 空間 O(h)（h = 木の高さ。再帰の呼び出しスタック）
     */
    public boolean optimal(TreeNode root, int targetSum) {
        if (root == null) {
            return false;
        }
        int remain = targetSum - root.val;
        if (root.left == null && root.right == null) {
            return remain == 0;
        }
        return optimal(root.left, remain) || optimal(root.right, remain);
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解: 全部の道を集める） ---");
        System.out.println(a.bruteForce(TreeNode.of(5, 4, 8, 11, null, 13, 4, 7, 2, null, null, null, 1), 22));  // 期待値: true
        System.out.println(a.bruteForce(TreeNode.of(1, 2, 3), 5));                                              // 期待値: false
        System.out.println(a.bruteForce(TreeNode.of(), 0));                                                     // 期待値: false

        System.out.println("--- optimal（最適解: 残りを引きながら再帰） ---");
        System.out.println(a.optimal(TreeNode.of(5, 4, 8, 11, null, 13, 4, 7, 2, null, null, null, 1), 22));  // 期待値: true
        System.out.println(a.optimal(TreeNode.of(1, 2, 3), 5));                                              // 期待値: false
        System.out.println(a.optimal(TreeNode.of(), 0));                                                     // 期待値: false
    }
}
