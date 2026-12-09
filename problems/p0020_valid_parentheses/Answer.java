package problems.p0020_valid_parentheses;

import java.util.*;

/**
 * 20. Valid Parentheses の解答
 * 解説: problems/p0020_valid_parentheses/explanation.md（./run.sh 20 e）
 * 実行: ./run.sh 20 a
 */
public class Answer {

    /**
     * 愚直解: 隣り合った "()" "[]" "{}" を消せなくなるまで消し続け、空になれば正しい。
     * 時間 O(n^2) / 空間 O(n)
     */
    public boolean bruteForce(String s) {
        String prev;
        do {
            prev = s;
            s = s.replace("()", "").replace("[]", "").replace("{}", "");
        } while (!s.equals(prev));
        return s.isEmpty();
    }

    /**
     * 最適解: 開きかっこをスタックに積み、閉じかっこが来たら一番上と対応しているか確かめる。
     * 時間 O(n) / 空間 O(n)
     */
    public boolean optimal(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(') {
                stack.push(')');
            } else if (c == '[') {
                stack.push(']');
            } else if (c == '{') {
                stack.push('}');
            } else if (stack.isEmpty() || stack.pop() != c) {
                return false;
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解） ---");
        System.out.println(a.bruteForce("()"));     // 期待値: true
        System.out.println(a.bruteForce("()[]{}")); // 期待値: true
        System.out.println(a.bruteForce("(]"));     // 期待値: false
        System.out.println(a.bruteForce("([])"));   // 期待値: true
        System.out.println(a.bruteForce("([)]"));   // 期待値: false

        System.out.println("--- optimal（最適解） ---");
        System.out.println(a.optimal("()"));     // 期待値: true
        System.out.println(a.optimal("()[]{}")); // 期待値: true
        System.out.println(a.optimal("(]"));     // 期待値: false
        System.out.println(a.optimal("([])"));   // 期待値: true
        System.out.println(a.optimal("([)]"));   // 期待値: false
    }
}
