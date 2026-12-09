package problems.p0350_intersection_of_two_arrays_ii;

import java.util.*;

/**
 * 350. Intersection of Two Arrays II の解答
 * 解説: problems/p0350_intersection_of_two_arrays_ii/explanation.md（./run.sh 350 e）
 * 実行: ./run.sh 350 a
 */
public class Answer {

    /**
     * 愚直解: nums1 の各要素について、nums2 から「まだ使っていない同じ値」を探して使用済みにする。
     * 時間 O(n * m) / 空間 O(m)（使用済みフラグ。返り値の分は除く）
     */
    public int[] bruteForce(int[] nums1, int[] nums2) {
        boolean[] used = new boolean[nums2.length];
        int[] result = new int[Math.min(nums1.length, nums2.length)];
        int k = 0;
        for (int x : nums1) {
            for (int j = 0; j < nums2.length; j++) {
                if (!used[j] && nums2[j] == x) {
                    used[j] = true;
                    result[k] = x;
                    k++;
                    break;
                }
            }
        }
        return Arrays.copyOf(result, k); // 先頭 k 個だけを取り出す
    }

    /**
     * 最適解: nums1 の「値 → 出現回数」を HashMap で数え、nums2 を見ながら残り回数があれば使う。
     * 時間 O(n + m) / 空間 O(n)（返り値の分は除く）
     */
    public int[] optimal(int[] nums1, int[] nums2) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int x : nums1) {
            count.merge(x, 1, Integer::sum);
        }
        int[] result = new int[Math.min(nums1.length, nums2.length)];
        int k = 0;
        for (int x : nums2) {
            int c = count.getOrDefault(x, 0);
            if (c > 0) {
                count.put(x, c - 1);
                result[k] = x;
                k++;
            }
        }
        return Arrays.copyOf(result, k);
    }

    /**
     * 別解: 両方をソートし、先頭から2つのポインタで同じ値を拾う（配列がソート済みなら追加メモリ不要）。
     * 時間 O(n log n + m log m) / 空間 O(log n + log m)（ソート内部で使う分。返り値の分は除く）
     */
    public int[] sortTwoPointers(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        int[] result = new int[Math.min(nums1.length, nums2.length)];
        int i = 0;
        int j = 0;
        int k = 0;
        while (i < nums1.length && j < nums2.length) {
            if (nums1[i] < nums2[j]) {
                i++;
            } else if (nums1[i] > nums2[j]) {
                j++;
            } else {
                result[k] = nums1[i];
                k++;
                i++;
                j++;
            }
        }
        return Arrays.copyOf(result, k);
    }

    public static void main(String[] args) {
        Answer a = new Answer();
        // 結果の順番は自由（例2 は [4, 9] でも [9, 4] でも正解）

        System.out.println("--- bruteForce（愚直解） ---");
        System.out.println(Arrays.toString(a.bruteForce(new int[]{1, 2, 2, 1}, new int[]{2, 2})));       // 期待値: [2, 2]
        System.out.println(Arrays.toString(a.bruteForce(new int[]{4, 9, 5}, new int[]{9, 4, 9, 8, 4}))); // 期待値: [4, 9]

        System.out.println("--- optimal（最適解） ---");
        System.out.println(Arrays.toString(a.optimal(new int[]{1, 2, 2, 1}, new int[]{2, 2})));       // 期待値: [2, 2]
        System.out.println(Arrays.toString(a.optimal(new int[]{4, 9, 5}, new int[]{9, 4, 9, 8, 4}))); // 期待値: [9, 4]

        System.out.println("--- sortTwoPointers（ソート + 2つのポインタ） ---");
        System.out.println(Arrays.toString(a.sortTwoPointers(new int[]{1, 2, 2, 1}, new int[]{2, 2})));       // 期待値: [2, 2]
        System.out.println(Arrays.toString(a.sortTwoPointers(new int[]{4, 9, 5}, new int[]{9, 4, 9, 8, 4}))); // 期待値: [4, 9]
    }
}
