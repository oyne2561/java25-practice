package problems.p0202_happy_number;

import java.util.*;

/**
 * 202. Happy Number の解答
 * 解説: problems/p0202_happy_number/explanation.md（./run.sh 202 e）
 * 実行: ./run.sh 202 a
 */
public class Answer {

    /** 各桁の数字の2乗の和を返す。 */
    private int next(int n) {
        int sum = 0;
        while (n > 0) {
            int d = n % 10;
            sum += d * d;
            n /= 10;
        }
        return sum;
    }

    /**
     * 愚直解: 出てきた数を HashSet に覚え、同じ数が再び出たら循環と判定する。
     * 時間 O(log n) / 空間 O(log n)
     */
    public boolean bruteForce(int n) {
        Set<Integer> seen = new HashSet<>();
        while (n != 1 && !seen.contains(n)) {
            seen.add(n);
            n = next(n);
        }
        return n == 1;
    }

    /**
     * 最適解: フロイドの循環検出法。遅い方は1歩、速い方は2歩ずつ進め、出会ったら循環。
     * 時間 O(log n) / 空間 O(1)
     */
    public boolean optimal(int n) {
        int slow = n;
        int fast = next(n);
        while (fast != 1 && slow != fast) {
            slow = next(slow);
            fast = next(next(fast));
        }
        return fast == 1;
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解: HashSet） ---");
        System.out.println(a.bruteForce(19)); // 期待値: true
        System.out.println(a.bruteForce(2));  // 期待値: false

        System.out.println("--- optimal（最適解: フロイドの循環検出） ---");
        System.out.println(a.optimal(19)); // 期待値: true
        System.out.println(a.optimal(2));  // 期待値: false
    }
}
