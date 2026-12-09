package problems.p0191_number_of_1_bits;

import java.util.*;

/**
 * 191. Number of 1 Bits
 * https://leetcode.com/problems/number-of-1-bits/
 *
 * 問題文: problems/p0191_number_of_1_bits/README.md（./run.sh 191 show）
 * 実行:   ./run.sh 191
 */
public class Solution {

    public int hammingWeight(int n) {
        // TODO: ここに解答を書く
        return 0;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.hammingWeight(11));         // 期待値: 3
        System.out.println(s.hammingWeight(128));        // 期待値: 1
        System.out.println(s.hammingWeight(2147483645)); // 期待値: 30
    }
}
