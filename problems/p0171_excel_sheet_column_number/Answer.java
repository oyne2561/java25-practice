package problems.p0171_excel_sheet_column_number;

import java.util.*;

/**
 * 171. Excel Sheet Column Number の解答
 * 解説: problems/p0171_excel_sheet_column_number/explanation.md（./run.sh 171 e）
 * 実行: ./run.sh 171 a
 */
public class Answer {

    /**
     * 愚直解: 右から k 番目の文字に 26^k を掛けて足す。26^k は毎回ループで計算し直す。
     * 時間 O(L^2) / 空間 O(1)（L は文字列の長さ）
     */
    public int bruteForce(String columnTitle) {
        int n = columnTitle.length();
        int result = 0;
        for (int i = 0; i < n; i++) {
            int digit = columnTitle.charAt(i) - 'A' + 1; // 'A' → 1, ..., 'Z' → 26
            int k = n - 1 - i;                           // 右から数えた位置
            int weight = 1;
            for (int j = 0; j < k; j++) {
                weight *= 26;
            }
            result += digit * weight;
        }
        return result;
    }

    /**
     * 最適解: 左から1文字ずつ「これまでの値 × 26 + 今の文字の値」で更新する（ホーナー法）。
     * 時間 O(L) / 空間 O(1)
     */
    public int optimal(String columnTitle) {
        int result = 0;
        for (int i = 0; i < columnTitle.length(); i++) {
            int digit = columnTitle.charAt(i) - 'A' + 1;
            result = result * 26 + digit;
        }
        return result;
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解: 桁ごとに 26^k を計算） ---");
        System.out.println(a.bruteForce("A"));  // 期待値: 1
        System.out.println(a.bruteForce("AB")); // 期待値: 28
        System.out.println(a.bruteForce("ZY")); // 期待値: 701

        System.out.println("--- optimal（最適解: ホーナー法） ---");
        System.out.println(a.optimal("A"));  // 期待値: 1
        System.out.println(a.optimal("AB")); // 期待値: 28
        System.out.println(a.optimal("ZY")); // 期待値: 701
    }
}
