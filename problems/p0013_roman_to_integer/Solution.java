package problems.p0013_roman_to_integer;

import java.util.*;

/**
 * 13. Roman to Integer
 * https://leetcode.com/problems/roman-to-integer/
 *
 * 問題文: problems/p0013_roman_to_integer/README.md（./run.sh 13 show）
 * 実行:   ./run.sh 13
 */
public class Solution {

    public int romanToInt(String s) {
        // TODO: ここに解答を書く
        return 0;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.romanToInt("III"));     // 期待値: 3
        System.out.println(s.romanToInt("LVIII"));   // 期待値: 58
        System.out.println(s.romanToInt("MCMXCIV")); // 期待値: 1994
    }
}
