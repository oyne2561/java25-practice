package problems.p0028_find_the_index_of_the_first_occurrence_in_a_string;

import java.util.*;

/**
 * 28. Find the Index of the First Occurrence in a String
 * https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/
 *
 * 問題文: problems/p0028_find_the_index_of_the_first_occurrence_in_a_string/README.md（./run.sh 28 show）
 * 実行:   ./run.sh 28
 */
public class Solution {

    public int strStr(String haystack, String needle) {
        // TODO: ここに解答を書く
        return 0;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.strStr("sadbutsad", "sad")); // 期待値: 0
        System.out.println(s.strStr("leetcode", "leeto")); // 期待値: -1
    }
}
