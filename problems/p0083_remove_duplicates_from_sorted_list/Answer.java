package problems.p0083_remove_duplicates_from_sorted_list;

import java.util.*;

import common.ListNode;

/**
 * 83. Remove Duplicates from Sorted List の解答
 * 解説: problems/p0083_remove_duplicates_from_sorted_list/explanation.md（./run.sh 83 e）
 * 実行: ./run.sh 83 a
 */
public class Answer {

    /**
     * 愚直解: 各ノードについて、それより後ろにある同じ値のノードをすべて取り除く（ソート済みを使わない）。
     * 時間 O(n^2) / 空間 O(1)
     */
    public ListNode bruteForce(ListNode head) {
        for (ListNode cur = head; cur != null; cur = cur.next) {
            ListNode prev = cur;
            while (prev.next != null) {
                if (prev.next.val == cur.val) {
                    prev.next = prev.next.next; // 同じ値のノードを飛ばす
                } else {
                    prev = prev.next;
                }
            }
        }
        return head;
    }

    /**
     * 最適解: ソート済みなので重複は必ず隣り合う。次のノードが同じ値なら飛ばす、を1回の走査で行う。
     * 時間 O(n) / 空間 O(1)
     */
    public ListNode optimal(ListNode head) {
        ListNode cur = head;
        while (cur != null && cur.next != null) {
            if (cur.next.val == cur.val) {
                cur.next = cur.next.next; // cur は進めずに、新しい next ともう一度比べる
            } else {
                cur = cur.next;
            }
        }
        return head;
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解） ---");
        System.out.println(ListNode.toString(a.bruteForce(ListNode.of(1, 1, 2))));       // 期待値: 1 -> 2
        System.out.println(ListNode.toString(a.bruteForce(ListNode.of(1, 1, 2, 3, 3)))); // 期待値: 1 -> 2 -> 3

        System.out.println("--- optimal（最適解） ---");
        System.out.println(ListNode.toString(a.optimal(ListNode.of(1, 1, 2))));       // 期待値: 1 -> 2
        System.out.println(ListNode.toString(a.optimal(ListNode.of(1, 1, 2, 3, 3)))); // 期待値: 1 -> 2 -> 3
    }
}
