package problems.p0028_find_the_index_of_the_first_occurrence_in_a_string;

import java.util.*;

/**
 * 28. Find the Index of the First Occurrence in a String の解答
 * 解説: problems/p0028_find_the_index_of_the_first_occurrence_in_a_string/explanation.md（./run.sh 28 e）
 * 実行: ./run.sh 28 a
 */
public class Answer {

    /**
     * 愚直解: haystack の各開始位置について、needle と1文字ずつ比べる。
     * 時間 O((n - m + 1) * m)（n = haystack の長さ, m = needle の長さ）/ 空間 O(1)
     */
    public int bruteForce(String haystack, String needle) {
        int n = haystack.length();
        int m = needle.length();
        for (int start = 0; start + m <= n; start++) {
            int k = 0;
            while (k < m && haystack.charAt(start + k) == needle.charAt(k)) {
                k++;
            }
            if (k == m) {
                return start;
            }
        }
        return -1;
    }

    /**
     * 最適解: KMP 法。needle の「接頭辞と接尾辞が一致する長さ」の表を作り、
     * 食い違ったときに haystack 側を戻さずに比較を続ける。
     * 時間 O(n + m) / 空間 O(m)
     */
    public int optimal(String haystack, String needle) {
        int n = haystack.length();
        int m = needle.length();

        // lps[i] = needle[0..i] の「真の接頭辞」と「接尾辞」が一致する最大の長さ
        int[] lps = new int[m];
        int len = 0;
        for (int i = 1; i < m; i++) {
            while (len > 0 && needle.charAt(i) != needle.charAt(len)) {
                len = lps[len - 1];
            }
            if (needle.charAt(i) == needle.charAt(len)) {
                len++;
            }
            lps[i] = len;
        }

        int k = 0; // needle の何文字目まで一致しているか
        for (int i = 0; i < n; i++) {
            while (k > 0 && haystack.charAt(i) != needle.charAt(k)) {
                k = lps[k - 1];
            }
            if (haystack.charAt(i) == needle.charAt(k)) {
                k++;
            }
            if (k == m) {
                return i - m + 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解） ---");
        System.out.println(a.bruteForce("sadbutsad", "sad")); // 期待値: 0
        System.out.println(a.bruteForce("leetcode", "leeto")); // 期待値: -1

        System.out.println("--- optimal（最適解: KMP 法） ---");
        System.out.println(a.optimal("sadbutsad", "sad")); // 期待値: 0
        System.out.println(a.optimal("leetcode", "leeto")); // 期待値: -1
    }
}
