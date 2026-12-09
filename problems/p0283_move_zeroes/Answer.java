package problems.p0283_move_zeroes;

import java.util.*;

/**
 * 283. Move Zeroes の解答
 * 解説: problems/p0283_move_zeroes/explanation.md（./run.sh 283 e）
 * 実行: ./run.sh 283 a
 */
public class Answer {

    /**
     * 愚直解: 0 を見つけるたびに、その後ろを全部1つ左にずらし、空いた末尾に 0 を置く。
     * 時間 O(n^2) / 空間 O(1)
     */
    public void bruteForce(int[] nums) {
        int end = nums.length; // [end, n) はすでに末尾へ移した 0
        int i = 0;
        while (i < end) {
            if (nums[i] == 0) {
                for (int j = i; j < end - 1; j++) {
                    nums[j] = nums[j + 1];
                }
                nums[end - 1] = 0;
                end--;
                // ずらした結果 nums[i] に新しい値が来たので i は進めない
            } else {
                i++;
            }
        }
    }

    /**
     * 2パス解: 0 でない要素を前から詰めて書き、残りを 0 で埋める。
     * 時間 O(n) / 空間 O(1)
     */
    public void twoPass(int[] nums) {
        int write = 0;
        for (int x : nums) {
            if (x != 0) {
                nums[write] = x;
                write++;
            }
        }
        while (write < nums.length) {
            nums[write] = 0;
            write++;
        }
    }

    /**
     * 最適解: 0 でない要素を見つけたら write の位置と入れ替える（1パス）。
     * 入れ替えが必要なときだけ書き込むので、書き込み回数が少ない。
     * 時間 O(n) / 空間 O(1)
     */
    public void optimal(int[] nums) {
        int write = 0; // 次に 0 でない要素を置く位置
        for (int read = 0; read < nums.length; read++) {
            if (nums[read] != 0) {
                if (read != write) {
                    int tmp = nums[write];
                    nums[write] = nums[read];
                    nums[read] = tmp;
                }
                write++;
            }
        }
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解） ---");
        int[] b1 = {0, 1, 0, 3, 12};
        a.bruteForce(b1);
        System.out.println(Arrays.toString(b1)); // 期待値: [1, 3, 12, 0, 0]
        int[] b2 = {0};
        a.bruteForce(b2);
        System.out.println(Arrays.toString(b2)); // 期待値: [0]

        System.out.println("--- twoPass（詰めてから 0 で埋める） ---");
        int[] t1 = {0, 1, 0, 3, 12};
        a.twoPass(t1);
        System.out.println(Arrays.toString(t1)); // 期待値: [1, 3, 12, 0, 0]
        int[] t2 = {0};
        a.twoPass(t2);
        System.out.println(Arrays.toString(t2)); // 期待値: [0]

        System.out.println("--- optimal（最適解） ---");
        int[] o1 = {0, 1, 0, 3, 12};
        a.optimal(o1);
        System.out.println(Arrays.toString(o1)); // 期待値: [1, 3, 12, 0, 0]
        int[] o2 = {0};
        a.optimal(o2);
        System.out.println(Arrays.toString(o2)); // 期待値: [0]
    }
}
