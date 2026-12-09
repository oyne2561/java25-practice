package problems.p0020_valid_parentheses;

import java.util.*;

/**
 * 20. Valid Parentheses
 * https://leetcode.com/problems/valid-parentheses/
 *
 * 問題文: problems/p0020_valid_parentheses/README.md（./run.sh 20 show）
 * 実行:   ./run.sh 20
 */
public class Solution {

    public boolean isValid(String s) {
        // TODO: ここに解答を書く
        return false;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.isValid("()"));     // 期待値: true
        System.out.println(s.isValid("()[]{}")); // 期待値: true
        System.out.println(s.isValid("(]"));     // 期待値: false
        System.out.println(s.isValid("([])"));   // 期待値: true
        System.out.println(s.isValid("([)]"));   // 期待値: false
    }
}
