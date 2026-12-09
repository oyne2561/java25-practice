package problems.p0206_reverse_linked_list;

import java.util.*;

import common.ListNode;

/**
 * 206. Reverse Linked List の解答
 * 解説: problems/p0206_reverse_linked_list/explanation.md（./run.sh 206 e）
 * 実行: ./run.sh 206 a
 */
public class Answer {

    /**
     * 愚直解: 値をスタックに積み、取り出した順（逆順）に新しいリストを作る。
     * 時間 O(n) / 空間 O(n)
     */
    public ListNode bruteForce(ListNode head) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (ListNode cur = head; cur != null; cur = cur.next) {
            stack.push(cur.val);
        }
        ListNode dummy = new ListNode();
        ListNode tail = dummy;
        while (!stack.isEmpty()) {
            tail.next = new ListNode(stack.pop());
            tail = tail.next;
        }
        return dummy.next;
    }

    /**
     * 最適解（反復）: prev / cur の2ポインタで、各ノードの next を1つ前のノードに向け直していく。
     * 時間 O(n) / 空間 O(1)
     */
    public ListNode optimal(ListNode head) {
        ListNode prev = null;
        ListNode cur = head;
        while (cur != null) {
            ListNode next = cur.next; // 向きを変える前に、次のノードを退避しておく
            cur.next = prev;
            prev = cur;
            cur = next;
        }
        return prev;
    }

    /**
     * 別解（再帰）: head.next 以降を先に逆順にし、最後に head をその末尾につなぐ。
     * 時間 O(n) / 空間 O(n)（再帰の呼び出しスタック）
     */
    public ListNode recursive(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode newHead = recursive(head.next);
        head.next.next = head; // 自分の次のノード（逆順後は末尾）から自分を指させる
        head.next = null;
        return newHead;
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解） ---");
        System.out.println(ListNode.toString(a.bruteForce(ListNode.of(1, 2, 3, 4, 5)))); // 期待値: 5 -> 4 -> 3 -> 2 -> 1
        System.out.println(ListNode.toString(a.bruteForce(ListNode.of(1, 2))));          // 期待値: 2 -> 1
        System.out.println(ListNode.toString(a.bruteForce(ListNode.of())));              // 期待値: []

        System.out.println("--- optimal（最適解: 反復） ---");
        System.out.println(ListNode.toString(a.optimal(ListNode.of(1, 2, 3, 4, 5)))); // 期待値: 5 -> 4 -> 3 -> 2 -> 1
        System.out.println(ListNode.toString(a.optimal(ListNode.of(1, 2))));          // 期待値: 2 -> 1
        System.out.println(ListNode.toString(a.optimal(ListNode.of())));              // 期待値: []

        System.out.println("--- recursive（別解: 再帰） ---");
        System.out.println(ListNode.toString(a.recursive(ListNode.of(1, 2, 3, 4, 5)))); // 期待値: 5 -> 4 -> 3 -> 2 -> 1
        System.out.println(ListNode.toString(a.recursive(ListNode.of(1, 2))));          // 期待値: 2 -> 1
        System.out.println(ListNode.toString(a.recursive(ListNode.of())));              // 期待値: []
    }
}
