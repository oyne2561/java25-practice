package problems.p0009_palindrome_number;

import java.util.*;

/**
 * 9. Palindrome Number の解答
 * 解説: problems/p0009_palindrome_number/explanation.md（./run.sh 9 e）
 * 実行: ./run.sh 9 a
 */
public class Answer {

    /**
     * 愚直解: 文字列に変換し、両端から1文字ずつ比べる。
     * 時間 O(d) / 空間 O(d)（d は桁数）
     */
    public boolean bruteForce(int x) {
        String s = String.valueOf(x);
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    /**
     * 最適解: 下半分の桁だけを数値として反転し、上半分と比べる（文字列を使わない）。
     * 時間 O(d) / 空間 O(1)
     */
    public boolean optimal(int x) {
        // 負の数と、0 以外で末尾が 0 の数は回文になりえない
        if (x < 0 || (x % 10 == 0 && x != 0)) {
            return false;
        }
        int reversed = 0;
        while (x > reversed) {
            reversed = reversed * 10 + x % 10;
            x /= 10;
        }
        // 桁数が奇数のときは真ん中の桁が reversed 側に入るので / 10 で取り除く
        return x == reversed || x == reversed / 10;
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解: 文字列化） ---");
        System.out.println(a.bruteForce(121));  // 期待値: true
        System.out.println(a.bruteForce(-121)); // 期待値: false
        System.out.println(a.bruteForce(10));   // 期待値: false

        System.out.println("--- optimal（最適解: 半分だけ数値で反転） ---");
        System.out.println(a.optimal(121));  // 期待値: true
        System.out.println(a.optimal(-121)); // 期待値: false
        System.out.println(a.optimal(10));   // 期待値: false
    }
}
