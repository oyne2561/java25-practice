package problems.p0234_palindrome_linked_list;

import java.util.*;

import common.ListNode;

/**
 * 234. Palindrome Linked List
 * https://leetcode.com/problems/palindrome-linked-list/
 *
 * 問題文: problems/p0234_palindrome_linked_list/README.md（./run.sh 234 show）
 * 実行:   ./run.sh 234
 *
 * ListNode は common/ListNode.java（ListNode.of(1, 2, 3) で作れる）
 */
public class Solution {

    public boolean isPalindrome(ListNode head) {
        // TODO: ここに解答を書く
        return false;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.isPalindrome(ListNode.of(1, 2, 2, 1))); // 期待値: true
        System.out.println(s.isPalindrome(ListNode.of(1, 2)));       // 期待値: false
    }
}
