package problems.p0205_isomorphic_strings;

import java.util.*;

/**
 * 205. Isomorphic Strings
 * https://leetcode.com/problems/isomorphic-strings/
 *
 * 問題文: problems/p0205_isomorphic_strings/README.md（./run.sh 205 show）
 * 実行:   ./run.sh 205
 */
public class Solution {

    public boolean isIsomorphic(String s, String t) {
        // TODO: ここに解答を書く
        return false;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.isIsomorphic("egg", "add"));     // 期待値: true
        System.out.println(s.isIsomorphic("f11", "b23"));     // 期待値: false
        System.out.println(s.isIsomorphic("paper", "title")); // 期待値: true
    }
}
