package problems.p0014_longest_common_prefix;

import java.util.*;

/**
 * 14. Longest Common Prefix
 * https://leetcode.com/problems/longest-common-prefix/
 *
 * 問題文: problems/p0014_longest_common_prefix/README.md（./run.sh 14 show）
 * 実行:   ./run.sh 14
 */
public class Solution {

    public String longestCommonPrefix(String[] strs) {
        // TODO: ここに解答を書く
        return "";
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println("\"" + s.longestCommonPrefix(new String[]{"flower", "flow", "flight"}) + "\""); // 期待値: "fl"
        System.out.println("\"" + s.longestCommonPrefix(new String[]{"dog", "racecar", "car"}) + "\"");    // 期待値: ""（空文字列）
    }
}
