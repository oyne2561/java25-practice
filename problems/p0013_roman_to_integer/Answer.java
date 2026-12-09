package problems.p0013_roman_to_integer;

import java.util.*;

/**
 * 13. Roman to Integer の解答
 * 解説: problems/p0013_roman_to_integer/explanation.md（./run.sh 13 e）
 * 実行: ./run.sh 13 a
 */
public class Answer {

    /**
     * 素直な解法: 先に6通りの「2文字の組（IV, IX, XL, XC, CD, CM）」を調べ、
     * 当てはまらなければ1文字として読む。
     * 時間 O(n) / 空間 O(1)
     */
    public int bruteForce(String s) {
        Map<String, Integer> values = new HashMap<>();
        values.put("I", 1);
        values.put("V", 5);
        values.put("X", 10);
        values.put("L", 50);
        values.put("C", 100);
        values.put("D", 500);
        values.put("M", 1000);
        values.put("IV", 4);
        values.put("IX", 9);
        values.put("XL", 40);
        values.put("XC", 90);
        values.put("CD", 400);
        values.put("CM", 900);

        int total = 0;
        int i = 0;
        while (i < s.length()) {
            if (i + 1 < s.length() && values.containsKey(s.substring(i, i + 2))) {
                total += values.get(s.substring(i, i + 2));
                i += 2;
            } else {
                total += values.get(s.substring(i, i + 1));
                i += 1;
            }
        }
        return total;
    }

    /**
     * 工夫した解法: 右隣の記号より小さければ引き、そうでなければ足す。
     * 時間 O(n) / 空間 O(1)
     */
    public int optimal(String s) {
        int total = 0;
        for (int i = 0; i < s.length(); i++) {
            int cur = value(s.charAt(i));
            if (i + 1 < s.length() && cur < value(s.charAt(i + 1))) {
                total -= cur;
            } else {
                total += cur;
            }
        }
        return total;
    }

    private int value(char c) {
        return switch (c) {
            case 'I' -> 1;
            case 'V' -> 5;
            case 'X' -> 10;
            case 'L' -> 50;
            case 'C' -> 100;
            case 'D' -> 500;
            case 'M' -> 1000;
            default -> 0;
        };
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（素直な解法: 2文字の組を先に調べる） ---");
        System.out.println(a.bruteForce("III"));     // 期待値: 3
        System.out.println(a.bruteForce("LVIII"));   // 期待値: 58
        System.out.println(a.bruteForce("MCMXCIV")); // 期待値: 1994

        System.out.println("--- optimal（工夫した解法: 右隣と比べて足す/引く） ---");
        System.out.println(a.optimal("III"));     // 期待値: 3
        System.out.println(a.optimal("LVIII"));   // 期待値: 58
        System.out.println(a.optimal("MCMXCIV")); // 期待値: 1994
    }
}
