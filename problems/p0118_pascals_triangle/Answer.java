package problems.p0118_pascals_triangle;

import java.util.*;

/**
 * 118. Pascal's Triangle の解答
 * 解説: problems/p0118_pascals_triangle/explanation.md（./run.sh 118 e）
 * 実行: ./run.sh 118 a
 */
public class Answer {

    /**
     * 愚直解: 「上の2つの和」という定義をそのまま再帰で書き、各マスを毎回計算し直す。
     * 時間 O(2^numRows) / 空間 O(numRows)（再帰の深さ。返り値の分は除く）
     */
    public List<List<Integer>> bruteForce(int numRows) {
        List<List<Integer>> result = new ArrayList<>();
        for (int r = 0; r < numRows; r++) {
            List<Integer> row = new ArrayList<>();
            for (int c = 0; c <= r; c++) {
                row.add(value(r, c));
            }
            result.add(row);
        }
        return result;
    }

    /** r 行目（0 始まり）の c 番目の値を再帰で求める */
    private int value(int r, int c) {
        if (c == 0 || c == r) {
            return 1;
        }
        return value(r - 1, c - 1) + value(r - 1, c);
    }

    /**
     * 最適解: 1つ上の行（すでに作った行）を使って次の行を作る（動的計画法）。
     * 時間 O(numRows^2) / 空間 O(1)（返り値の分は除く）
     */
    public List<List<Integer>> optimal(int numRows) {
        List<List<Integer>> result = new ArrayList<>();
        for (int r = 0; r < numRows; r++) {
            List<Integer> row = new ArrayList<>();
            for (int c = 0; c <= r; c++) {
                if (c == 0 || c == r) {
                    row.add(1);
                } else {
                    List<Integer> prev = result.get(r - 1);
                    row.add(prev.get(c - 1) + prev.get(c));
                }
            }
            result.add(row);
        }
        return result;
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解） ---");
        System.out.println(a.bruteForce(5)); // 期待値: [[1], [1, 1], [1, 2, 1], [1, 3, 3, 1], [1, 4, 6, 4, 1]]
        System.out.println(a.bruteForce(1)); // 期待値: [[1]]

        System.out.println("--- optimal（最適解） ---");
        System.out.println(a.optimal(5)); // 期待値: [[1], [1, 1], [1, 2, 1], [1, 3, 3, 1], [1, 4, 6, 4, 1]]
        System.out.println(a.optimal(1)); // 期待値: [[1]]
    }
}
