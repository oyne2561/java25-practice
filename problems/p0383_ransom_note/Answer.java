package problems.p0383_ransom_note;

import java.util.*;

/**
 * 383. Ransom Note の解答
 * 解説: problems/p0383_ransom_note/explanation.md（./run.sh 383 e）
 * 実行: ./run.sh 383 a
 */
public class Answer {

    /**
     * 愚直解: ransomNote の各文字について、magazine からまだ使っていない同じ文字を探し、使用済みの印を付ける。
     * 時間 O(r * m)（r = ransomNote の長さ, m = magazine の長さ）/ 空間 O(m)
     */
    public boolean bruteForce(String ransomNote, String magazine) {
        boolean[] used = new boolean[magazine.length()];
        for (int i = 0; i < ransomNote.length(); i++) {
            char c = ransomNote.charAt(i);
            boolean found = false;
            for (int j = 0; j < magazine.length(); j++) {
                if (!used[j] && magazine.charAt(j) == c) {
                    used[j] = true;
                    found = true;
                    break;
                }
            }
            if (!found) {
                return false;
            }
        }
        return true;
    }

    /**
     * 最適解: magazine の文字の個数を int[26] に数え、ransomNote の文字を1つ使うごとに減らす。
     * 時間 O(r + m) / 空間 O(1)
     */
    public boolean optimal(String ransomNote, String magazine) {
        if (ransomNote.length() > magazine.length()) {
            return false;
        }
        int[] count = new int[26];
        for (int i = 0; i < magazine.length(); i++) {
            count[magazine.charAt(i) - 'a']++;
        }
        for (int i = 0; i < ransomNote.length(); i++) {
            int idx = ransomNote.charAt(i) - 'a';
            count[idx]--;
            if (count[idx] < 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解） ---");
        System.out.println(a.bruteForce("a", "b"));    // 期待値: false
        System.out.println(a.bruteForce("aa", "ab"));  // 期待値: false
        System.out.println(a.bruteForce("aa", "aab")); // 期待値: true

        System.out.println("--- optimal（最適解） ---");
        System.out.println(a.optimal("a", "b"));    // 期待値: false
        System.out.println(a.optimal("aa", "ab"));  // 期待値: false
        System.out.println(a.optimal("aa", "aab")); // 期待値: true
    }
}
