# 191. Number of 1 Bits

- 難易度: Easy
- トピック: Divide and Conquer, Bit Manipulation
- 元の問題: [https://leetcode.com/problems/number-of-1-bits/](https://leetcode.com/problems/number-of-1-bits/)
- 自分の解答を実行: `./run.sh 191`（`Solution.java`）
- 解答を実行: `./run.sh 191 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

正の整数 `n` が与えられます。`n` を2進数で表したときに **1 になっているビットの個数**（ハミング重み とも呼ばれます）を返す関数を書いてください。

**例1:**

- 入力: `n = 11`
- 出力: `3`
- 説明: 2進数で表すと **1011** で、1 のビットは全部で3個です。

**例2:**

- 入力: `n = 128`
- 出力: `1`
- 説明: 2進数で表すと **10000000** で、1 のビットは全部で1個です。

**例3:**

- 入力: `n = 2147483645`
- 出力: `30`
- 説明: 2進数で表すと **1111111111111111111111111111101** で、1 のビットは全部で30個です。

**制約:**

- `1 <= n <= 2^31 - 1`

**発展（Follow-up）:** この関数が何度も呼び出される場合、どのように最適化しますか？

## English (original)

Given a positive integer `n`, write a function that returns the number of set bits in its binary representation (also known as the Hamming weight).

**Example 1:**

**Input:** n = 11

**Output:** 3

**Explanation:**

The input binary string **1011** has a total of three set bits.

**Example 2:**

**Input:** n = 128

**Output:** 1

**Explanation:**

The input binary string **10000000** has a total of one set bit.

**Example 3:**

**Input:** n = 2147483645

**Output:** 30

**Explanation:**

The input binary string **1111111111111111111111111111101** has a total of thirty set bits.

**Constraints:**

- `1 <= n <= 2^31 - 1`

**Follow up:** If this function is called many times, how would you optimize it?
