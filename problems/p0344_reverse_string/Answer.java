package problems.p0344_reverse_string;

import java.util.*;

/**
 * 344. Reverse String の解答
 * 解説: problems/p0344_reverse_string/explanation.md（./run.sh 344 e）
 * 実行: ./run.sh 344 a
 */
public class Answer {

    /**
     * 素直な解法: 逆順にした新しい配列を作り、それを元の配列に書き戻す。
     * 時間 O(n) / 空間 O(n)（問題の「追加メモリ O(1)」の条件は満たさない）
     */
    public void bruteForce(char[] s) {
        int n = s.length;
        char[] reversed = new char[n];
        for (int i = 0; i < n; i++) {
            reversed[i] = s[n - 1 - i];
        }
        for (int i = 0; i < n; i++) {
            s[i] = reversed[i];
        }
    }

    /**
     * 最適解: 両端から2つのポインタを寄せながら、左右の文字を入れ替える。
     * 時間 O(n) / 空間 O(1)
     */
    public void optimal(char[] s) {
        int left = 0;
        int right = s.length - 1;
        while (left < right) {
            char tmp = s[left];
            s[left] = s[right];
            s[right] = tmp;
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（素直な解法: 別の配列にコピー） ---");
        char[] b1 = {'h', 'e', 'l', 'l', 'o'};
        a.bruteForce(b1);
        System.out.println(Arrays.toString(b1)); // 期待値: [o, l, l, e, h]
        char[] b2 = {'H', 'a', 'n', 'n', 'a', 'h'};
        a.bruteForce(b2);
        System.out.println(Arrays.toString(b2)); // 期待値: [h, a, n, n, a, H]

        System.out.println("--- optimal（最適解: 両端から入れ替え） ---");
        char[] o1 = {'h', 'e', 'l', 'l', 'o'};
        a.optimal(o1);
        System.out.println(Arrays.toString(o1)); // 期待値: [o, l, l, e, h]
        char[] o2 = {'H', 'a', 'n', 'n', 'a', 'h'};
        a.optimal(o2);
        System.out.println(Arrays.toString(o2)); // 期待値: [h, a, n, n, a, H]
    }
}
