package problems.p0383_ransom_note;

import java.util.*;

/**
 * 383. Ransom Note
 * https://leetcode.com/problems/ransom-note/
 *
 * 問題文: problems/p0383_ransom_note/README.md（./run.sh 383 show）
 * 実行:   ./run.sh 383
 */
public class Solution {

    public boolean canConstruct(String ransomNote, String magazine) {
        // TODO: ここに解答を書く
        return false;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.canConstruct("a", "b"));    // 期待値: false
        System.out.println(s.canConstruct("aa", "ab"));  // 期待値: false
        System.out.println(s.canConstruct("aa", "aab")); // 期待値: true
    }
}
