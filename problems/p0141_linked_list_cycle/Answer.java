package problems.p0141_linked_list_cycle;

import java.util.*;

import common.ListNode;

/**
 * 141. Linked List Cycle の解答
 * 解説: problems/p0141_linked_list_cycle/explanation.md（./run.sh 141 e）
 * 実行: ./run.sh 141 a
 */
public class Answer {

    /**
     * 愚直解（HashSet）: 通ったノード（の参照）を HashSet に覚え、同じノードに再び来たら循環あり。
     * 時間 O(n) / 空間 O(n)
     */
    public boolean bruteForce(ListNode head) {
        Set<ListNode> visited = new HashSet<>();
        for (ListNode cur = head; cur != null; cur = cur.next) {
            if (!visited.add(cur)) { // add は「すでに入っていた」とき false を返す
                return true;
            }
        }
        return false;
    }

    /**
     * 最適解（2ポインタ / フロイドの循環検出法）: 1歩ずつ進む slow と2歩ずつ進む fast が出会えば循環あり。
     * 時間 O(n) / 空間 O(1)
     */
    public boolean optimal(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) { // 値ではなく「同じノードか」を参照で比べる
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解: HashSet） ---");
        System.out.println(a.bruteForce(buildCycle(new int[]{3, 2, 0, -4}, 1))); // 期待値: true
        System.out.println(a.bruteForce(buildCycle(new int[]{1, 2}, 0)));        // 期待値: true
        System.out.println(a.bruteForce(buildCycle(new int[]{1}, -1)));          // 期待値: false

        System.out.println("--- optimal（最適解: 2ポインタ） ---");
        System.out.println(a.optimal(buildCycle(new int[]{3, 2, 0, -4}, 1))); // 期待値: true
        System.out.println(a.optimal(buildCycle(new int[]{1, 2}, 0)));        // 期待値: true
        System.out.println(a.optimal(buildCycle(new int[]{1}, -1)));          // 期待値: false
    }

    /** values からリストを作り、末尾の next を添字 pos のノードにつなぐ（pos = -1 なら循環なし）。 */
    private static ListNode buildCycle(int[] values, int pos) {
        ListNode head = ListNode.of(values);
        if (pos < 0) {
            return head;
        }
        ListNode tail = head;
        ListNode target = null;
        for (int i = 0; tail != null; i++) {
            if (i == pos) {
                target = tail;
            }
            if (tail.next == null) {
                break;
            }
            tail = tail.next;
        }
        tail.next = target;
        return head;
    }
}
