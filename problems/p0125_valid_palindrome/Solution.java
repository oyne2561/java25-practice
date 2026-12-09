package problems.p0125_valid_palindrome;

import java.util.*;

/**
 * 125. Valid Palindrome
 * https://leetcode.com/problems/valid-palindrome/
 *
 * 問題文: problems/p0125_valid_palindrome/README.md（./run.sh 125 show）
 * 実行:   ./run.sh 125
 */
public class Solution {

    public boolean isPalindrome(String s) {
        // TODO: ここに解答を書く
        return false;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.isPalindrome("A man, a plan, a canal: Panama")); // 期待値: true
        System.out.println(s.isPalindrome("race a car"));                     // 期待値: false
        System.out.println(s.isPalindrome(" "));                              // 期待値: true
    }
}
