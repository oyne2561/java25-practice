package problems.p0021_merge_two_sorted_lists;

import java.util.*;

import common.ListNode;

/**
 * 21. Merge Two Sorted Lists
 * https://leetcode.com/problems/merge-two-sorted-lists/
 *
 * 問題文: problems/p0021_merge_two_sorted_lists/README.md（./run.sh 21 show）
 * 実行:   ./run.sh 21
 *
 * ListNode は common/ListNode.java（ListNode.of(1, 2, 3) で作れる）
 */
public class Solution {

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        // TODO: ここに解答を書く
        return null;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(ListNode.toString(s.mergeTwoLists(ListNode.of(1, 2, 4), ListNode.of(1, 3, 4)))); // 期待値: 1 -> 1 -> 2 -> 3 -> 4 -> 4
        System.out.println(ListNode.toString(s.mergeTwoLists(ListNode.of(), ListNode.of())));               // 期待値: []
        System.out.println(ListNode.toString(s.mergeTwoLists(ListNode.of(), ListNode.of(0))));              // 期待値: 0
    }
}
