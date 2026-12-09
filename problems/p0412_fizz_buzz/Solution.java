package problems.p0412_fizz_buzz;

import java.util.*;

/**
 * 412. Fizz Buzz
 * https://leetcode.com/problems/fizz-buzz/
 *
 * 問題文: problems/p0412_fizz_buzz/README.md（./run.sh 412 show）
 * 実行:   ./run.sh 412
 */
public class Solution {

    public List<String> fizzBuzz(int n) {
        // TODO: ここに解答を書く
        return new ArrayList<>();
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.fizzBuzz(3));  // 期待値: [1, 2, Fizz]
        System.out.println(s.fizzBuzz(5));  // 期待値: [1, 2, Fizz, 4, Buzz]
        System.out.println(s.fizzBuzz(15)); // 期待値: [1, 2, Fizz, 4, Buzz, Fizz, 7, 8, Fizz, Buzz, 11, Fizz, 13, 14, FizzBuzz]
    }
}
