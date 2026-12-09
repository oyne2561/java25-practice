package problems.p0191_number_of_1_bits;

import java.util.*;

/**
 * 191. Number of 1 Bits の解答
 * 解説: problems/p0191_number_of_1_bits/explanation.md（./run.sh 191 e）
 * 実行: ./run.sh 191 a
 */
public class Answer {

    /**
     * 愚直解: 32 ビットを1つずつ調べ、最下位ビットが 1 なら数える。
     * 時間 O(32) = O(1) / 空間 O(1)
     */
    public int bruteForce(int n) {
        int count = 0;
        for (int i = 0; i < 32; i++) {
            count += n & 1;
            n >>>= 1; // 符号なし右シフト（負の数でも左から 0 が入る）
        }
        return count;
    }

    /**
     * 最適解: n & (n - 1) で一番右の 1 を消し、消せた回数を数える。
     * 時間 O(1 の個数) / 空間 O(1)
     */
    public int optimal(int n) {
        int count = 0;
        while (n != 0) {
            n &= n - 1;
            count++;
        }
        return count;
    }

    /** 0〜255 の各値に含まれる 1 の個数を前計算した表 */
    private static final int[] TABLE = new int[256];
    static {
        for (int i = 1; i < 256; i++) {
            TABLE[i] = TABLE[i >> 1] + (i & 1);
        }
    }

    /**
     * 別解（Follow-up）: 8 ビットずつ区切り、前計算した表を引いて足す。何度も呼ばれる場合に有効。
     * 時間 O(1)（表引き4回） / 空間 O(256)
     */
    public int lookupTable(int n) {
        return TABLE[n & 0xff]
                + TABLE[(n >>> 8) & 0xff]
                + TABLE[(n >>> 16) & 0xff]
                + TABLE[(n >>> 24) & 0xff];
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解: 32ビットを1つずつ） ---");
        System.out.println(a.bruteForce(11));         // 期待値: 3
        System.out.println(a.bruteForce(128));        // 期待値: 1
        System.out.println(a.bruteForce(2147483645)); // 期待値: 30

        System.out.println("--- optimal（最適解: n & (n - 1)） ---");
        System.out.println(a.optimal(11));         // 期待値: 3
        System.out.println(a.optimal(128));        // 期待値: 1
        System.out.println(a.optimal(2147483645)); // 期待値: 30

        System.out.println("--- lookupTable（別解: 8ビットごとの表引き） ---");
        System.out.println(a.lookupTable(11));         // 期待値: 3
        System.out.println(a.lookupTable(128));        // 期待値: 1
        System.out.println(a.lookupTable(2147483645)); // 期待値: 30
    }
}
