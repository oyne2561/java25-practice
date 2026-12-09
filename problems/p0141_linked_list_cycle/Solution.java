package problems.p0141_linked_list_cycle;

import java.util.*;

import common.ListNode;

/**
 * 141. Linked List Cycle
 * https://leetcode.com/problems/linked-list-cycle/
 *
 * 問題文: problems/p0141_linked_list_cycle/README.md（./run.sh 141 show）
 * 実行:   ./run.sh 141
 *
 * ListNode は common/ListNode.java（ListNode.of(1, 2, 3) で作れる）
 */
public class Solution {

    public boolean hasCycle(ListNode head) {
        // TODO: ここに解答を書く
        return false;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.hasCycle(buildCycle(new int[]{3, 2, 0, -4}, 1))); // 期待値: true
        System.out.println(s.hasCycle(buildCycle(new int[]{1, 2}, 0)));        // 期待値: true
        System.out.println(s.hasCycle(buildCycle(new int[]{1}, -1)));          // 期待値: false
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
