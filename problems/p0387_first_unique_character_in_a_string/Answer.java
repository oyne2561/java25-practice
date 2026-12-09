package problems.p0387_first_unique_character_in_a_string;

import java.util.*;

/**
 * 387. First Unique Character in a String の解答
 * 解説: problems/p0387_first_unique_character_in_a_string/explanation.md（./run.sh 387 e）
 * 実行: ./run.sh 387 a
 */
public class Answer {

    /**
     * 愚直解: 各位置 i について、他の位置に同じ文字があるかを全部調べる。
     * 時間 O(n^2) / 空間 O(1)
     */
    public int bruteForce(String s) {
        int n = s.length();
        for (int i = 0; i < n; i++) {
            boolean unique = true;
            for (int j = 0; j < n; j++) {
                if (i != j && s.charAt(i) == s.charAt(j)) {
                    unique = false;
                    break;
                }
            }
            if (unique) {
                return i;
            }
        }
        return -1;
    }

    /**
     * 最適解: 1回目の走査で int[26] に各文字の出現回数を数え、2回目の走査で回数が 1 の最初の文字を探す。
     * 時間 O(n) / 空間 O(1)
     */
    public int optimal(String s) {
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
        }
        for (int i = 0; i < s.length(); i++) {
            if (count[s.charAt(i) - 'a'] == 1) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解） ---");
        System.out.println(a.bruteForce("leetcode"));     // 期待値: 0
        System.out.println(a.bruteForce("loveleetcode")); // 期待値: 2
        System.out.println(a.bruteForce("aabb"));         // 期待値: -1

        System.out.println("--- optimal（最適解） ---");
        System.out.println(a.optimal("leetcode"));     // 期待値: 0
        System.out.println(a.optimal("loveleetcode")); // 期待値: 2
        System.out.println(a.optimal("aabb"));         // 期待値: -1
    }
}
