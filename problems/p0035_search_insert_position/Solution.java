package problems.p0035_search_insert_position;

import java.util.*;

/**
 * 35. Search Insert Position
 * https://leetcode.com/problems/search-insert-position/
 *
 * 問題文: problems/p0035_search_insert_position/README.md（./run.sh 35 show）
 * 実行:   ./run.sh 35
 */
public class Solution {

    public int searchInsert(int[] nums, int target) {
        // TODO: ここに解答を書く
        return 0;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.searchInsert(new int[]{1, 3, 5, 6}, 5)); // 期待値: 2
        System.out.println(s.searchInsert(new int[]{1, 3, 5, 6}, 2)); // 期待値: 1
        System.out.println(s.searchInsert(new int[]{1, 3, 5, 6}, 7)); // 期待値: 4
    }
}
