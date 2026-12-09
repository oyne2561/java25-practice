package problems.p0014_longest_common_prefix;

import java.util.*;

/**
 * 14. Longest Common Prefix の解答
 * 解説: problems/p0014_longest_common_prefix/explanation.md（./run.sh 14 e）
 * 実行: ./run.sh 14 a
 */
public class Answer {

    /**
     * 愚直解: 先頭の文字列の接頭辞を長い順に作り、全文字列がそれで始まるかを毎回調べる。
     * 時間 O(m^2 * n)（m = 先頭の文字列の長さ, n = 文字列の個数）/ 空間 O(m)
     */
    public String bruteForce(String[] strs) {
        String first = strs[0];
        for (int len = first.length(); len >= 0; len--) {
            String prefix = first.substring(0, len);
            boolean ok = true;
            for (String str : strs) {
                if (!str.startsWith(prefix)) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                return prefix;
            }
        }
        return "";
    }

    /**
     * 最適解: 縦に見る。i 文字目が全文字列で同じかを i = 0 から順に確かめ、食い違ったら止める。
     * 時間 O(S)（S = 全文字数の合計）/ 空間 O(1)（答えの文字列を除く）
     */
    public String optimal(String[] strs) {
        String first = strs[0];
        for (int i = 0; i < first.length(); i++) {
            char c = first.charAt(i);
            for (int k = 1; k < strs.length; k++) {
                if (i >= strs[k].length() || strs[k].charAt(i) != c) {
                    return first.substring(0, i);
                }
            }
        }
        return first;
    }

    /**
     * 別解: ソートすると辞書順で最初と最後の文字列が最も違うので、その2つの共通接頭辞だけ調べればよい。
     * 時間 O(m * n log n) / 空間 O(n)（ソート用）
     */
    public String sortFirstLast(String[] strs) {
        String[] sorted = strs.clone();
        Arrays.sort(sorted);
        String a = sorted[0];
        String b = sorted[sorted.length - 1];
        int i = 0;
        while (i < a.length() && i < b.length() && a.charAt(i) == b.charAt(i)) {
            i++;
        }
        return a.substring(0, i);
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解） ---");
        System.out.println("\"" + a.bruteForce(new String[]{"flower", "flow", "flight"}) + "\""); // 期待値: "fl"
        System.out.println("\"" + a.bruteForce(new String[]{"dog", "racecar", "car"}) + "\"");    // 期待値: ""（空文字列）

        System.out.println("--- optimal（最適解: 縦に比較） ---");
        System.out.println("\"" + a.optimal(new String[]{"flower", "flow", "flight"}) + "\""); // 期待値: "fl"
        System.out.println("\"" + a.optimal(new String[]{"dog", "racecar", "car"}) + "\"");    // 期待値: ""（空文字列）

        System.out.println("--- sortFirstLast（別解: ソートして両端を比較） ---");
        System.out.println("\"" + a.sortFirstLast(new String[]{"flower", "flow", "flight"}) + "\""); // 期待値: "fl"
        System.out.println("\"" + a.sortFirstLast(new String[]{"dog", "racecar", "car"}) + "\"");    // 期待値: ""（空文字列）
    }
}
