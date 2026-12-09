package problems.p0206_reverse_linked_list;

import java.util.*;

import common.ListNode;

/**
 * 206. Reverse Linked List
 * https://leetcode.com/problems/reverse-linked-list/
 *
 * 問題文: problems/p0206_reverse_linked_list/README.md（./run.sh 206 show）
 * 実行:   ./run.sh 206
 *
 * ListNode は common/ListNode.java（ListNode.of(1, 2, 3) で作れる）
 */
public class Solution {

    public ListNode reverseList(ListNode head) {
        // TODO: ここに解答を書く
        return null;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(ListNode.toString(s.reverseList(ListNode.of(1, 2, 3, 4, 5)))); // 期待値: 5 -> 4 -> 3 -> 2 -> 1
        System.out.println(ListNode.toString(s.reverseList(ListNode.of(1, 2))));          // 期待値: 2 -> 1
        System.out.println(ListNode.toString(s.reverseList(ListNode.of())));              // 期待値: []
    }
}
