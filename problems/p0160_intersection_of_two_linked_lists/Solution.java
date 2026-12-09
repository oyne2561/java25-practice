package problems.p0160_intersection_of_two_linked_lists;

import java.util.*;

import common.ListNode;

/**
 * 160. Intersection of Two Linked Lists
 * https://leetcode.com/problems/intersection-of-two-linked-lists/
 *
 * 問題文: problems/p0160_intersection_of_two_linked_lists/README.md（./run.sh 160 show）
 * 実行:   ./run.sh 160
 *
 * ListNode は common/ListNode.java（ListNode.of(1, 2, 3) で作れる）
 */
public class Solution {

    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        // TODO: ここに解答を書く
        return null;
    }

    public static void main(String[] args) {
        Solution s = new Solution();

        ListNode[] ex1 = buildIntersected(8, new int[]{4, 1, 8, 4, 5}, new int[]{5, 6, 1, 8, 4, 5}, 2, 3);
        System.out.println(valueOf(s.getIntersectionNode(ex1[0], ex1[1]))); // 期待値: 8

        ListNode[] ex2 = buildIntersected(2, new int[]{1, 9, 1, 2, 4}, new int[]{3, 2, 4}, 3, 1);
        System.out.println(valueOf(s.getIntersectionNode(ex2[0], ex2[1]))); // 期待値: 2

        ListNode[] ex3 = buildIntersected(0, new int[]{2, 6, 4}, new int[]{1, 5}, 3, 2);
        System.out.println(valueOf(s.getIntersectionNode(ex3[0], ex3[1]))); // 期待値: null
    }

    /**
     * LeetCode のジャッジと同じ入力から2つのリストを作り、{headA, headB} を返す。
     * intersectVal != 0 なら、listA[skipA] 以降のノードを B の skipB 個目の後ろにも共有させる。
     */
    private static ListNode[] buildIntersected(int intersectVal, int[] listA, int[] listB, int skipA, int skipB) {
        if (intersectVal == 0) {
            return new ListNode[]{ListNode.of(listA), ListNode.of(listB)};
        }
        ListNode common = ListNode.of(Arrays.copyOfRange(listA, skipA, listA.length));
        ListNode headA = attach(Arrays.copyOfRange(listA, 0, skipA), common);
        ListNode headB = attach(Arrays.copyOfRange(listB, 0, skipB), common);
        return new ListNode[]{headA, headB};
    }

    /** prefix の値でリストを作り、その末尾に tail をつなぐ（prefix が空なら tail をそのまま返す）。 */
    private static ListNode attach(int[] prefix, ListNode tail) {
        ListNode dummy = new ListNode();
        ListNode cur = dummy;
        for (int v : prefix) {
            cur.next = new ListNode(v);
            cur = cur.next;
        }
        cur.next = tail;
        return dummy.next;
    }

    private static String valueOf(ListNode node) {
        return node == null ? "null" : String.valueOf(node.val);
    }
}
