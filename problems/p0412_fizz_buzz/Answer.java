package problems.p0412_fizz_buzz;

import java.util.*;

/**
 * 412. Fizz Buzz の解答
 * 解説: problems/p0412_fizz_buzz/explanation.md（./run.sh 412 e）
 * 実行: ./run.sh 412 a
 */
public class Answer {

    /**
     * 素直な解法: 15 → 3 → 5 の順に割り切れるかを if で判定する。
     * 時間 O(n) / 空間 O(1)（答えのリストを除く）
     */
    public List<String> bruteForce(int n) {
        List<String> answer = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            if (i % 15 == 0) {
                answer.add("FizzBuzz");
            } else if (i % 3 == 0) {
                answer.add("Fizz");
            } else if (i % 5 == 0) {
                answer.add("Buzz");
            } else {
                answer.add(String.valueOf(i));
            }
        }
        return answer;
    }

    /**
     * 工夫した解法: 3 で割り切れれば "Fizz"、5 で割り切れれば "Buzz" を連結し、空なら数字にする。
     * 条件が増えても if を1つ足すだけで済む。
     * 時間 O(n) / 空間 O(1)（答えのリストを除く）
     */
    public List<String> optimal(int n) {
        List<String> answer = new ArrayList<>(n);
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            sb.setLength(0);
            if (i % 3 == 0) {
                sb.append("Fizz");
            }
            if (i % 5 == 0) {
                sb.append("Buzz");
            }
            answer.add(sb.length() == 0 ? String.valueOf(i) : sb.toString());
        }
        return answer;
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（素直な解法: if で場合分け） ---");
        System.out.println(a.bruteForce(3));  // 期待値: [1, 2, Fizz]
        System.out.println(a.bruteForce(5));  // 期待値: [1, 2, Fizz, 4, Buzz]
        System.out.println(a.bruteForce(15)); // 期待値: [1, 2, Fizz, 4, Buzz, Fizz, 7, 8, Fizz, Buzz, 11, Fizz, 13, 14, FizzBuzz]

        System.out.println("--- optimal（工夫した解法: 文字列を連結） ---");
        System.out.println(a.optimal(3));  // 期待値: [1, 2, Fizz]
        System.out.println(a.optimal(5));  // 期待値: [1, 2, Fizz, 4, Buzz]
        System.out.println(a.optimal(15)); // 期待値: [1, 2, Fizz, 4, Buzz, Fizz, 7, 8, Fizz, Buzz, 11, Fizz, 13, 14, FizzBuzz]
    }
}
