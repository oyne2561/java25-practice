package playground;

import common.ListNode;
import common.TreeNode;

import java.util.*;

/**
 * 自由に練習するためのファイル。何を書いても OK。
 *
 * 実行: ./run.sh play
 *
 * common の ListNode / TreeNode もそのまま使える。
 *   ListNode head = ListNode.of(1, 2, 3);
 *   TreeNode root = TreeNode.of(3, 9, 20, null, null, 15, 7);
 */
public class Playground {

    public static void main(String[] args) {
        System.out.println("Hello, Java " + Runtime.version().feature() + "!");

        // ---- ここから自由に書く ----
        List<Integer> list = new ArrayList<>(List.of(3, 1, 2));
        Collections.sort(list);
        System.out.println(list); // [1, 2, 3]

        Map<String, Integer> count = new HashMap<>();
        for (String w : "a b a c b a".split(" ")) {
            count.merge(w, 1, Integer::sum);
        }
        System.out.println(count); // {a=3, b=2, c=1}

        System.out.println(ListNode.of(1, 2, 3));               // 1 -> 2 -> 3
        System.out.println(TreeNode.of(3, 9, 20, null, null, 15, 7)); // [3, 9, 20, null, null, 15, 7]
    }
}
