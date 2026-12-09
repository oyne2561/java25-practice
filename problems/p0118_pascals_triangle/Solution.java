package problems.p0118_pascals_triangle;

import java.util.*;

/**
 * 118. Pascal's Triangle
 * https://leetcode.com/problems/pascals-triangle/
 *
 * 問題文: problems/p0118_pascals_triangle/README.md（./run.sh 118 show）
 * 実行:   ./run.sh 118
 */
public class Solution {

    public List<List<Integer>> generate(int numRows) {
        // TODO: ここに解答を書く
        return new ArrayList<>();
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.generate(5)); // 期待値: [[1], [1, 1], [1, 2, 1], [1, 3, 3, 1], [1, 4, 6, 4, 1]]
        System.out.println(s.generate(1)); // 期待値: [[1]]
    }
}
