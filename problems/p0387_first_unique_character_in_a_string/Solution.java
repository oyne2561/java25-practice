package problems.p0387_first_unique_character_in_a_string;

import java.util.*;

/**
 * 387. First Unique Character in a String
 * https://leetcode.com/problems/first-unique-character-in-a-string/
 *
 * 問題文: problems/p0387_first_unique_character_in_a_string/README.md（./run.sh 387 show）
 * 実行:   ./run.sh 387
 */
public class Solution {

    public int firstUniqChar(String s) {
        // TODO: ここに解答を書く
        return 0;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.firstUniqChar("leetcode"));     // 期待値: 0
        System.out.println(s.firstUniqChar("loveleetcode")); // 期待値: 2
        System.out.println(s.firstUniqChar("aabb"));         // 期待値: -1
    }
}
