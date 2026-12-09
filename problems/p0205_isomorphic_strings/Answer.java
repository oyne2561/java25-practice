package problems.p0205_isomorphic_strings;

import java.util.*;

/**
 * 205. Isomorphic Strings の解答
 * 解説: problems/p0205_isomorphic_strings/explanation.md（./run.sh 205 e）
 * 実行: ./run.sh 205 a
 */
public class Answer {

    /**
     * 愚直解: すべての位置の組 (i, j) について、「s で同じ文字か」と「t で同じ文字か」が一致するかを調べる。
     * 時間 O(n^2) / 空間 O(1)
     */
    public boolean bruteForce(String s, String t) {
        int n = s.length();
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                boolean sameInS = s.charAt(i) == s.charAt(j);
                boolean sameInT = t.charAt(i) == t.charAt(j);
                if (sameInS != sameInT) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * 最適解: s→t と t→s の2方向の対応表を配列で持ち、1回の走査で矛盾がないか確かめる。
     * 時間 O(n) / 空間 O(1)（ASCII 256 文字分の配列2つ）
     */
    public boolean optimal(String s, String t) {
        int[] sToT = new int[256];
        int[] tToS = new int[256];
        Arrays.fill(sToT, -1);
        Arrays.fill(tToS, -1);
        for (int i = 0; i < s.length(); i++) {
            char a = s.charAt(i);
            char b = t.charAt(i);
            if (sToT[a] == -1 && tToS[b] == -1) {
                sToT[a] = b;
                tToS[b] = a;
            } else if (sToT[a] != b || tToS[b] != a) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解） ---");
        System.out.println(a.bruteForce("egg", "add"));     // 期待値: true
        System.out.println(a.bruteForce("f11", "b23"));     // 期待値: false
        System.out.println(a.bruteForce("paper", "title")); // 期待値: true

        System.out.println("--- optimal（最適解） ---");
        System.out.println(a.optimal("egg", "add"));     // 期待値: true
        System.out.println(a.optimal("f11", "b23"));     // 期待値: false
        System.out.println(a.optimal("paper", "title")); // 期待値: true
    }
}
