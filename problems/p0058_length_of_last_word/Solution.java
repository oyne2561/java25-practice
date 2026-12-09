package problems.p0058_length_of_last_word;

import java.util.*;

/**
 * 58. Length of Last Word
 * https://leetcode.com/problems/length-of-last-word/
 *
 * 問題文: problems/p0058_length_of_last_word/README.md（./run.sh 58 show）
 * 実行:   ./run.sh 58
 */
public class Solution {

    public int lengthOfLastWord(String s) {
        // TODO: ここに解答を書く
        return 0;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.lengthOfLastWord("Hello World"));                 // 期待値: 5
        System.out.println(s.lengthOfLastWord("   fly me   to   the moon  ")); // 期待値: 4
        System.out.println(s.lengthOfLastWord("luffy is still joyboy"));       // 期待値: 6
    }
}
