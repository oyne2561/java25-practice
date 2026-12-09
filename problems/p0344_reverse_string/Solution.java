package problems.p0344_reverse_string;

import java.util.*;

/**
 * 344. Reverse String
 * https://leetcode.com/problems/reverse-string/
 *
 * 問題文: problems/p0344_reverse_string/README.md（./run.sh 344 show）
 * 実行:   ./run.sh 344
 */
public class Solution {

    public void reverseString(char[] s) {
        // TODO: ここに解答を書く
    }

    public static void main(String[] args) {
        Solution s = new Solution();

        char[] s1 = {'h', 'e', 'l', 'l', 'o'};
        s.reverseString(s1);
        System.out.println(Arrays.toString(s1)); // 期待値: [o, l, l, e, h]

        char[] s2 = {'H', 'a', 'n', 'n', 'a', 'h'};
        s.reverseString(s2);
        System.out.println(Arrays.toString(s2)); // 期待値: [h, a, n, n, a, H]
    }
}
