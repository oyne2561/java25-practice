package problems.p0066_plus_one;

import java.math.BigInteger;
import java.util.*;

/**
 * 66. Plus One の解答
 * 解説: problems/p0066_plus_one/explanation.md（./run.sh 66 e）
 * 実行: ./run.sh 66 a
 */
public class Answer {

    /**
     * 素直な解法: 桁を文字列にして BigInteger に変換し、1を足して桁の配列に戻す。
     * （long だと最大 100 桁に収まらないので BigInteger を使う）
     * 時間 O(n^2) 程度（BigInteger と文字列の相互変換） / 空間 O(n)
     */
    public int[] bruteForce(int[] digits) {
        StringBuilder sb = new StringBuilder();
        for (int d : digits) {
            sb.append(d);
        }
        String s = new BigInteger(sb.toString()).add(BigInteger.ONE).toString();
        int[] result = new int[s.length()];
        for (int i = 0; i < s.length(); i++) {
            result[i] = s.charAt(i) - '0';
        }
        return result;
    }

    /**
     * 最適解: 筆算と同じく末尾から繰り上がりを処理する。
     * 9 未満の桁に当たったら +1 して終わり。全部 9 なら先頭に 1 を付けた新しい配列を作る。
     * 時間 O(n) / 空間 O(1)（全部 9 のときだけ O(n)）
     */
    public int[] optimal(int[] digits) {
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }
            digits[i] = 0; // 9 は 0 になって左へ繰り上がる
        }
        int[] result = new int[digits.length + 1]; // new int[] は 0 で初期化される
        result[0] = 1;
        return result;
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（素直な解法: BigInteger） ---");
        System.out.println(Arrays.toString(a.bruteForce(new int[]{1, 2, 3})));    // 期待値: [1, 2, 4]
        System.out.println(Arrays.toString(a.bruteForce(new int[]{4, 3, 2, 1}))); // 期待値: [4, 3, 2, 2]
        System.out.println(Arrays.toString(a.bruteForce(new int[]{9, 9, 9, 9}))); // 期待値: [1, 0, 0, 0, 0]
        System.out.println(Arrays.toString(a.bruteForce(new int[]{9})));          // 期待値: [1, 0]

        System.out.println("--- optimal（最適解） ---");
        System.out.println(Arrays.toString(a.optimal(new int[]{1, 2, 3})));    // 期待値: [1, 2, 4]
        System.out.println(Arrays.toString(a.optimal(new int[]{4, 3, 2, 1}))); // 期待値: [4, 3, 2, 2]
        System.out.println(Arrays.toString(a.optimal(new int[]{9, 9, 9, 9}))); // 期待値: [1, 0, 0, 0, 0]
        System.out.println(Arrays.toString(a.optimal(new int[]{9})));          // 期待値: [1, 0]
    }
}
