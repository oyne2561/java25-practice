package problems.p0125_valid_palindrome;

import java.util.*;

/**
 * 125. Valid Palindrome の解答
 * 解説: problems/p0125_valid_palindrome/explanation.md（./run.sh 125 e）
 * 実行: ./run.sh 125 a
 */
public class Answer {

    /**
     * 素直な解法: 英数字だけを小文字にして新しい文字列を作り、それを反転したものと比べる。
     * 時間 O(n) / 空間 O(n)
     */
    public boolean bruteForce(String s) {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                sb.append(Character.toLowerCase(c));
            }
        }
        String cleaned = sb.toString();
        String reversed = sb.reverse().toString();
        return cleaned.equals(reversed);
    }

    /**
     * 工夫した解法: 両端から2つのポインタを寄せ、英数字以外は飛ばしながら小文字同士で比べる。
     * 時間 O(n) / 空間 O(1)
     */
    public boolean optimal(String s) {
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（素直な解法: 整形して反転と比較） ---");
        System.out.println(a.bruteForce("A man, a plan, a canal: Panama")); // 期待値: true
        System.out.println(a.bruteForce("race a car"));                     // 期待値: false
        System.out.println(a.bruteForce(" "));                              // 期待値: true

        System.out.println("--- optimal（工夫した解法: 両端から2ポインタ） ---");
        System.out.println(a.optimal("A man, a plan, a canal: Panama")); // 期待値: true
        System.out.println(a.optimal("race a car"));                     // 期待値: false
        System.out.println(a.optimal(" "));                              // 期待値: true
    }
}
