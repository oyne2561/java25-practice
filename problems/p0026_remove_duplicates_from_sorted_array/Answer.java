package problems.p0026_remove_duplicates_from_sorted_array;

import java.util.*;

/**
 * 26. Remove Duplicates from Sorted Array の解答
 * 解説: problems/p0026_remove_duplicates_from_sorted_array/explanation.md（./run.sh 26 e）
 * 実行: ./run.sh 26 a
 */
public class Answer {

    /**
     * 愚直解: TreeSet に全要素を入れて重複を消し（小さい順に並ぶ）、nums の先頭に書き戻す。
     * 時間 O(n log n) / 空間 O(n)
     */
    public int bruteForce(int[] nums) {
        Set<Integer> set = new TreeSet<>();
        for (int x : nums) {
            set.add(x);
        }
        int k = 0;
        for (int x : set) {
            nums[k] = x;
            k++;
        }
        return k;
    }

    /**
     * 最適解: 2つのポインタ。i は「読む位置」、k は「次に書き込む位置」。
     * ソート済みなので、直前に書いた値 nums[k - 1] と違えば新しい値とわかる。
     * 時間 O(n) / 空間 O(1)
     */
    public int optimal(int[] nums) {
        int k = 1; // nums[0] は必ず残る
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[k - 1]) {
                nums[k] = nums[i];
                k++;
            }
        }
        return k;
    }

    /** 返り値 k と nums の先頭 k 要素を「k = 2, nums = [1, 2]」の形にする（表示用） */
    private static String format(int k, int[] nums) {
        return "k = " + k + ", nums = " + Arrays.toString(Arrays.copyOf(nums, k));
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解） ---");
        int[] b1 = {1, 1, 2};
        System.out.println(format(a.bruteForce(b1), b1)); // 期待値: k = 2, nums = [1, 2]
        int[] b2 = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        System.out.println(format(a.bruteForce(b2), b2)); // 期待値: k = 5, nums = [0, 1, 2, 3, 4]

        System.out.println("--- optimal（最適解） ---");
        int[] o1 = {1, 1, 2};
        System.out.println(format(a.optimal(o1), o1)); // 期待値: k = 2, nums = [1, 2]
        int[] o2 = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        System.out.println(format(a.optimal(o2), o2)); // 期待値: k = 5, nums = [0, 1, 2, 3, 4]
    }
}
