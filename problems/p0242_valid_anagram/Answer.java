package problems.p0242_valid_anagram;

import java.util.*;

/**
 * 242. Valid Anagram の解答
 * 解説: problems/p0242_valid_anagram/explanation.md（./run.sh 242 e）
 * 実行: ./run.sh 242 a
 */
public class Answer {

    /**
     * 素直な解法: 両方の文字を並べ替え（ソート）て、同じ並びになるか比べる。
     * 時間 O(n log n) / 空間 O(n)
     */
    public boolean bruteForce(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        char[] a = s.toCharArray();
        char[] b = t.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a, b);
    }

    /**
     * 最適解: int[26] のカウント配列で、s の文字は +1、t の文字は -1 して、最後に全部 0 か確かめる。
     * 時間 O(n) / 空間 O(1)
     */
    public boolean optimal(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }
        for (int c : count) {
            if (c != 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * 発展（Unicode 対応）: コードポイントごとの個数を HashMap で数える。
     * 時間 O(n) / 空間 O(k)（k = 文字の種類数）
     */
    public boolean unicodeHashMap(String s, String t) {
        Map<Integer, Integer> count = new HashMap<>();
        s.codePoints().forEach(cp -> count.merge(cp, 1, Integer::sum));
        t.codePoints().forEach(cp -> count.merge(cp, -1, Integer::sum));
        for (int c : count.values()) {
            if (c != 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（素直な解法: ソートして比較） ---");
        System.out.println(a.bruteForce("anagram", "nagaram")); // 期待値: true
        System.out.println(a.bruteForce("rat", "car"));         // 期待値: false

        System.out.println("--- optimal（最適解: int[26] で数える） ---");
        System.out.println(a.optimal("anagram", "nagaram")); // 期待値: true
        System.out.println(a.optimal("rat", "car"));         // 期待値: false

        System.out.println("--- unicodeHashMap（発展: HashMap で Unicode 対応） ---");
        System.out.println(a.unicodeHashMap("anagram", "nagaram")); // 期待値: true
        System.out.println(a.unicodeHashMap("rat", "car"));         // 期待値: false
    }
}
