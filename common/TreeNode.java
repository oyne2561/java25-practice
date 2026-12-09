package common;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/**
 * LeetCode と同じ二分木のノード。
 *
 * 使い方:
 *   // LeetCode の表記 root = [3,9,20,null,null,15,7] と同じ木を作る
 *   TreeNode root = TreeNode.of(3, 9, 20, null, null, 15, 7);
 *   System.out.println(root);  // "[3, 9, 20, null, null, 15, 7]"
 */
public class TreeNode {
    public int val;
    public TreeNode left;
    public TreeNode right;

    public TreeNode() {}

    public TreeNode(int val) {
        this.val = val;
    }

    public TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }

    /** LeetCode のレベル順表記（null で欠けた子を表す）から木を作る。空、または先頭が null なら null を返す。 */
    public static TreeNode of(Integer... values) {
        if (values.length == 0 || values[0] == null) {
            return null;
        }
        TreeNode root = new TreeNode(values[0]);
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        int i = 1;
        while (!queue.isEmpty() && i < values.length) {
            TreeNode node = queue.poll();
            if (i < values.length && values[i] != null) {
                node.left = new TreeNode(values[i]);
                queue.add(node.left);
            }
            i++;
            if (i < values.length && values[i] != null) {
                node.right = new TreeNode(values[i]);
                queue.add(node.right);
            }
            i++;
        }
        return root;
    }

    /** 木を LeetCode と同じレベル順表記の文字列にする。null なら "[]"。 */
    public static String toString(TreeNode root) {
        if (root == null) {
            return "[]";
        }
        return root.toString();
    }

    /** このノードを根とする木を LeetCode と同じレベル順表記（末尾の null は省略）で表示する。 */
    @Override
    public String toString() {
        List<String> out = new ArrayList<>();
        List<TreeNode> level = new ArrayList<>();
        level.add(this);
        while (!level.isEmpty()) {
            List<TreeNode> next = new ArrayList<>();
            for (TreeNode node : level) {
                if (node == null) {
                    out.add("null");
                } else {
                    out.add(String.valueOf(node.val));
                    next.add(node.left);
                    next.add(node.right);
                }
            }
            boolean allNull = next.stream().allMatch(n -> n == null);
            level = allNull ? new ArrayList<>() : next;
        }
        int end = out.size();
        while (end > 0 && out.get(end - 1).equals("null")) {
            end--;
        }
        return "[" + String.join(", ", out.subList(0, end)) + "]";
    }
}
