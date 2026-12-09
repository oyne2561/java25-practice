package problems.p0171_excel_sheet_column_number;

import java.util.*;

/**
 * 171. Excel Sheet Column Number
 * https://leetcode.com/problems/excel-sheet-column-number/
 *
 * 問題文: problems/p0171_excel_sheet_column_number/README.md（./run.sh 171 show）
 * 実行:   ./run.sh 171
 */
public class Solution {

    public int titleToNumber(String columnTitle) {
        // TODO: ここに解答を書く
        return 0;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.titleToNumber("A"));  // 期待値: 1
        System.out.println(s.titleToNumber("AB")); // 期待値: 28
        System.out.println(s.titleToNumber("ZY")); // 期待値: 701
    }
}
