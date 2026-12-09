package problems.p0027_remove_element;

import java.util.*;

/**
 * 27. Remove Element の解答
 * 解説: problems/p0027_remove_element/explanation.md（./run.sh 27 e）
 * 実行: ./run.sh 27 a
 */
public class Answer {

    /**
     * 愚直解: val を見つけるたびに、その後ろの要素を全部1つ左にずらして消す。
     * 時間 O(n^2) / 空間 O(1)
     */
    public int bruteForce(int[] nums, int val) {
        int len = nums.length; // 有効な要素の個数
        int i = 0;
        while (i < len) {
            if (nums[i] == val) {
                for (int j = i; j < len - 1; j++) {
                    nums[j] = nums[j + 1];
                }
                len--;
                // ずらした結果 nums[i] に新しい値が来たので i は進めない
            } else {
                i++;
            }
        }
        return len;
    }

    /**
     * 最適解: 2つのポインタ。val でない要素だけを先頭から順に書き込む（元の順番を保つ）。
     * 時間 O(n) / 空間 O(1)
     */
    public int optimal(int[] nums, int val) {
        int k = 0; // 次に書き込む位置
        for (int x : nums) {
            if (x != val) {
                nums[k] = x;
                k++;
            }
        }
        return k;
    }

    /**
     * 別解: val を見つけたら末尾の要素で上書きして配列を縮める（順番は変わる）。
     * val が少ないときに書き込み回数が少なくて済む。
     * 時間 O(n) / 空間 O(1)
     */
    public int swapWithEnd(int[] nums, int val) {
        int i = 0;
        int n = nums.length;
        while (i < n) {
            if (nums[i] == val) {
                nums[i] = nums[n - 1];
                n--;
                // 末尾から持ってきた値も val かもしれないので i は進めない
            } else {
                i++;
            }
        }
        return n;
    }

    /** 返り値 k と nums の先頭 k 要素を「k = 2, nums = [2, 2]」の形にする（表示用） */
    private static String format(int k, int[] nums) {
        return "k = " + k + ", nums = " + Arrays.toString(Arrays.copyOf(nums, k));
    }

    public static void main(String[] args) {
        Answer a = new Answer();
        // 例2 は先頭5個の並び順が自由（0, 0, 1, 3, 4 が入っていれば正解）

        System.out.println("--- bruteForce（愚直解） ---");
        int[] b1 = {3, 2, 2, 3};
        System.out.println(format(a.bruteForce(b1, 3), b1)); // 期待値: k = 2, nums = [2, 2]
        int[] b2 = {0, 1, 2, 2, 3, 0, 4, 2};
        System.out.println(format(a.bruteForce(b2, 2), b2)); // 期待値: k = 5, nums = [0, 1, 3, 0, 4]

        System.out.println("--- optimal（最適解） ---");
        int[] o1 = {3, 2, 2, 3};
        System.out.println(format(a.optimal(o1, 3), o1)); // 期待値: k = 2, nums = [2, 2]
        int[] o2 = {0, 1, 2, 2, 3, 0, 4, 2};
        System.out.println(format(a.optimal(o2, 2), o2)); // 期待値: k = 5, nums = [0, 1, 3, 0, 4]

        System.out.println("--- swapWithEnd（末尾と入れ替える別解） ---");
        int[] w1 = {3, 2, 2, 3};
        System.out.println(format(a.swapWithEnd(w1, 3), w1)); // 期待値: k = 2, nums = [2, 2]
        int[] w2 = {0, 1, 2, 2, 3, 0, 4, 2};
        System.out.println(format(a.swapWithEnd(w2, 2), w2)); // 期待値: k = 5, nums = [0, 1, 4, 0, 3]
    }
}
