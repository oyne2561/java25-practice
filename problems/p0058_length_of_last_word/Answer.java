package problems.p0058_length_of_last_word;

import java.util.*;

/**
 * 58. Length of Last Word の解答
 * 解説: problems/p0058_length_of_last_word/explanation.md（./run.sh 58 e）
 * 実行: ./run.sh 58 a
 */
public class Answer {

    /**
     * 素直な解法: 前後の空白を除いてから空白で分割し、最後の要素の長さを返す。
     * 時間 O(n) / 空間 O(n)
     */
    public int bruteForce(String s) {
        String[] words = s.trim().split(" +");
        return words[words.length - 1].length();
    }

    /**
     * 工夫した解法: 末尾から読み、末尾の空白を飛ばしてから、次の空白までの文字数を数える。
     * 時間 O(n)（最後の単語と末尾の空白の長さぶんだけ読む）/ 空間 O(1)
     */
    public int optimal(String s) {
        int i = s.length() - 1;
        while (i >= 0 && s.charAt(i) == ' ') {
            i--;
        }
        int length = 0;
        while (i >= 0 && s.charAt(i) != ' ') {
            length++;
            i--;
        }
        return length;
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（素直な解法: trim + split） ---");
        System.out.println(a.bruteForce("Hello World"));                 // 期待値: 5
        System.out.println(a.bruteForce("   fly me   to   the moon  ")); // 期待値: 4
        System.out.println(a.bruteForce("luffy is still joyboy"));       // 期待値: 6

        System.out.println("--- optimal（工夫した解法: 末尾から数える） ---");
        System.out.println(a.optimal("Hello World"));                 // 期待値: 5
        System.out.println(a.optimal("   fly me   to   the moon  ")); // 期待値: 4
        System.out.println(a.optimal("luffy is still joyboy"));       // 期待値: 6
    }
}
