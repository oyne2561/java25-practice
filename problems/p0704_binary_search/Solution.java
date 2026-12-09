package problems.p0704_binary_search;

import java.util.*;

/**
 * 704. Binary Search
 * https://leetcode.com/problems/binary-search/
 *
 * 問題文: problems/p0704_binary_search/README.md（./run.sh 704 show）
 * 実行:   ./run.sh 704
 */
public class Solution {

    public int search(int[] nums, int target) {
        // TODO: ここに解答を書く
        return -1;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.search(new int[]{-1, 0, 3, 5, 9, 12}, 9)); // 期待値: 4
        System.out.println(s.search(new int[]{-1, 0, 3, 5, 9, 12}, 2)); // 期待値: -1
    }
}
