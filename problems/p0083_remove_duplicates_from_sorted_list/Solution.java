package problems.p0083_remove_duplicates_from_sorted_list;

import java.util.*;

import common.ListNode;

/**
 * 83. Remove Duplicates from Sorted List
 * https://leetcode.com/problems/remove-duplicates-from-sorted-list/
 *
 * 問題文: problems/p0083_remove_duplicates_from_sorted_list/README.md（./run.sh 83 show）
 * 実行:   ./run.sh 83
 *
 * ListNode は common/ListNode.java（ListNode.of(1, 2, 3) で作れる）
 */
public class Solution {

    public ListNode deleteDuplicates(ListNode head) {
        // TODO: ここに解答を書く
        return null;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(ListNode.toString(s.deleteDuplicates(ListNode.of(1, 1, 2))));       // 期待値: 1 -> 2
        System.out.println(ListNode.toString(s.deleteDuplicates(ListNode.of(1, 1, 2, 3, 3)))); // 期待値: 1 -> 2 -> 3
    }
}
