package problems.p0203_remove_linked_list_elements;

import java.util.*;

import common.ListNode;

/**
 * 203. Remove Linked List Elements
 * https://leetcode.com/problems/remove-linked-list-elements/
 *
 * 問題文: problems/p0203_remove_linked_list_elements/README.md（./run.sh 203 show）
 * 実行:   ./run.sh 203
 *
 * ListNode は common/ListNode.java（ListNode.of(1, 2, 3) で作れる）
 */
public class Solution {

    public ListNode removeElements(ListNode head, int val) {
        // TODO: ここに解答を書く
        return null;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(ListNode.toString(s.removeElements(ListNode.of(1, 2, 6, 3, 4, 5, 6), 6))); // 期待値: 1 -> 2 -> 3 -> 4 -> 5
        System.out.println(ListNode.toString(s.removeElements(ListNode.of(), 1)));                    // 期待値: []
        System.out.println(ListNode.toString(s.removeElements(ListNode.of(7, 7, 7, 7), 7)));          // 期待値: []
    }
}
