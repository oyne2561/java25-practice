package problems.p0242_valid_anagram;

import java.util.*;

/**
 * 242. Valid Anagram
 * https://leetcode.com/problems/valid-anagram/
 *
 * 問題文: problems/p0242_valid_anagram/README.md（./run.sh 242 show）
 * 実行:   ./run.sh 242
 */
public class Solution {

    public boolean isAnagram(String s, String t) {
        // TODO: ここに解答を書く
        return false;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.isAnagram("anagram", "nagaram")); // 期待値: true
        System.out.println(s.isAnagram("rat", "car"));         // 期待値: false
    }
}
