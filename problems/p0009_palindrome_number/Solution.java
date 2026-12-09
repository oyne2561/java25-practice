package problems.p0009_palindrome_number;

import java.util.*;

/**
 * 9. Palindrome Number
 * https://leetcode.com/problems/palindrome-number/
 *
 * 問題文: problems/p0009_palindrome_number/README.md（./run.sh 9 show）
 * 実行:   ./run.sh 9
 */
public class Solution {

    public boolean isPalindrome(int x) {
        // TODO: ここに解答を書く
        return false;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.isPalindrome(121));  // 期待値: true
        System.out.println(s.isPalindrome(-121)); // 期待値: false
        System.out.println(s.isPalindrome(10));   // 期待値: false
    }
}
