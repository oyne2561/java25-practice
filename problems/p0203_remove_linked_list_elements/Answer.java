package problems.p0203_remove_linked_list_elements;

import java.util.*;

import common.ListNode;

/**
 * 203. Remove Linked List Elements の解答
 * 解説: problems/p0203_remove_linked_list_elements/explanation.md（./run.sh 203 e）
 * 実行: ./run.sh 203 a
 */
public class Answer {

    /**
     * 愚直解: val 以外の値を ArrayList に集め、新しいノードでリストを作り直す。
     * 時間 O(n) / 空間 O(n)
     */
    public ListNode bruteForce(ListNode head, int val) {
        List<Integer> kept = new ArrayList<>();
        for (ListNode cur = head; cur != null; cur = cur.next) {
            if (cur.val != val) {
                kept.add(cur.val);
            }
        }
        ListNode dummy = new ListNode();
        ListNode tail = dummy;
        for (int v : kept) {
            tail.next = new ListNode(v);
            tail = tail.next;
        }
        return dummy.next;
    }

    /**
     * 最適解（ダミーノード）: 先頭の前にダミーを置き、「次のノードが val なら飛ばす」をその場で行う。
     * 時間 O(n) / 空間 O(1)
     */
    public ListNode optimal(ListNode head, int val) {
        ListNode dummy = new ListNode(0, head);
        ListNode prev = dummy;
        while (prev.next != null) {
            if (prev.next.val == val) {
                prev.next = prev.next.next; // 削除したときは prev を進めない
            } else {
                prev = prev.next;
            }
        }
        return dummy.next;
    }

    /**
     * 別解（再帰）: 後ろを先に処理し、自分が val なら自分を飛ばして後ろの結果を返す。
     * 時間 O(n) / 空間 O(n)（再帰の呼び出しスタック）
     */
    public ListNode recursive(ListNode head, int val) {
        if (head == null) {
            return null;
        }
        head.next = recursive(head.next, val);
        return (head.val == val) ? head.next : head;
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解） ---");
        System.out.println(ListNode.toString(a.bruteForce(ListNode.of(1, 2, 6, 3, 4, 5, 6), 6))); // 期待値: 1 -> 2 -> 3 -> 4 -> 5
        System.out.println(ListNode.toString(a.bruteForce(ListNode.of(), 1)));                    // 期待値: []
        System.out.println(ListNode.toString(a.bruteForce(ListNode.of(7, 7, 7, 7), 7)));          // 期待値: []

        System.out.println("--- optimal（最適解: ダミーノード） ---");
        System.out.println(ListNode.toString(a.optimal(ListNode.of(1, 2, 6, 3, 4, 5, 6), 6))); // 期待値: 1 -> 2 -> 3 -> 4 -> 5
        System.out.println(ListNode.toString(a.optimal(ListNode.of(), 1)));                    // 期待値: []
        System.out.println(ListNode.toString(a.optimal(ListNode.of(7, 7, 7, 7), 7)));          // 期待値: []

        System.out.println("--- recursive（別解: 再帰） ---");
        System.out.println(ListNode.toString(a.recursive(ListNode.of(1, 2, 6, 3, 4, 5, 6), 6))); // 期待値: 1 -> 2 -> 3 -> 4 -> 5
        System.out.println(ListNode.toString(a.recursive(ListNode.of(), 1)));                    // 期待値: []
        System.out.println(ListNode.toString(a.recursive(ListNode.of(7, 7, 7, 7), 7)));          // 期待値: []
    }
}
