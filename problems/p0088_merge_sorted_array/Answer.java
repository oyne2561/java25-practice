package problems.p0088_merge_sorted_array;

import java.util.*;

/**
 * 88. Merge Sorted Array の解答
 * 解説: problems/p0088_merge_sorted_array/explanation.md（./run.sh 88 e）
 * 実行: ./run.sh 88 a
 */
public class Answer {

    /**
     * 愚直解: nums2 を nums1 の末尾（0 の部分）にコピーしてから、nums1 全体をソートする。
     * 時間 O((m + n) log(m + n)) / 空間 O(log(m + n))（ソート内部で使う分）
     */
    public void bruteForce(int[] nums1, int m, int[] nums2, int n) {
        for (int j = 0; j < n; j++) {
            nums1[m + j] = nums2[j];
        }
        Arrays.sort(nums1);
    }

    /**
     * 最適解: 後ろから埋める3つのポインタ。大きいほうを nums1 の末尾から順に置いていく。
     * 時間 O(m + n) / 空間 O(1)
     */
    public void optimal(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;     // nums1 の有効部分の末尾
        int j = n - 1;     // nums2 の末尾
        int w = m + n - 1; // 次に書き込む位置
        while (j >= 0) {   // nums2 を全部置けば、残りの nums1 はすでに正しい位置にある
            if (i >= 0 && nums1[i] > nums2[j]) {
                nums1[w] = nums1[i];
                i--;
            } else {
                nums1[w] = nums2[j];
                j--;
            }
            w--;
        }
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解） ---");
        int[] b1 = {1, 2, 3, 0, 0, 0};
        a.bruteForce(b1, 3, new int[]{2, 5, 6}, 3);
        System.out.println(Arrays.toString(b1)); // 期待値: [1, 2, 2, 3, 5, 6]
        int[] b2 = {1};
        a.bruteForce(b2, 1, new int[]{}, 0);
        System.out.println(Arrays.toString(b2)); // 期待値: [1]
        int[] b3 = {0};
        a.bruteForce(b3, 0, new int[]{1}, 1);
        System.out.println(Arrays.toString(b3)); // 期待値: [1]

        System.out.println("--- optimal（最適解） ---");
        int[] o1 = {1, 2, 3, 0, 0, 0};
        a.optimal(o1, 3, new int[]{2, 5, 6}, 3);
        System.out.println(Arrays.toString(o1)); // 期待値: [1, 2, 2, 3, 5, 6]
        int[] o2 = {1};
        a.optimal(o2, 1, new int[]{}, 0);
        System.out.println(Arrays.toString(o2)); // 期待値: [1]
        int[] o3 = {0};
        a.optimal(o3, 0, new int[]{1}, 1);
        System.out.println(Arrays.toString(o3)); // 期待値: [1]
    }
}
