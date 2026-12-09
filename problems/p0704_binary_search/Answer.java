package problems.p0704_binary_search;

import java.util.*;

/**
 * 704. Binary Search の解答
 * 解説: problems/p0704_binary_search/explanation.md（./run.sh 704 e）
 * 実行: ./run.sh 704 a
 */
public class Answer {

    /**
     * 愚直解: 左から順に1つずつ比べる（線形探索）。
     * 時間 O(n) / 空間 O(1)
     */
    public int bruteForce(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) {
                return i;
            }
        }
        return -1;
    }

    /**
     * 最適解: 二分探索。真ん中と比べて、答えがありえない半分を毎回捨てる。
     * 時間 O(log n) / 空間 O(1)
     */
    public int optimal(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1; // 探す範囲は [left, right]（両端を含む）
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;  // 答えは mid より右
            } else {
                right = mid - 1; // 答えは mid より左
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解） ---");
        System.out.println(a.bruteForce(new int[]{-1, 0, 3, 5, 9, 12}, 9)); // 期待値: 4
        System.out.println(a.bruteForce(new int[]{-1, 0, 3, 5, 9, 12}, 2)); // 期待値: -1

        System.out.println("--- optimal（最適解） ---");
        System.out.println(a.optimal(new int[]{-1, 0, 3, 5, 9, 12}, 9)); // 期待値: 4
        System.out.println(a.optimal(new int[]{-1, 0, 3, 5, 9, 12}, 2)); // 期待値: -1
    }
}
