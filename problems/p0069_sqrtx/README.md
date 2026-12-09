# 69. Sqrt(x)

- 難易度: Easy
- トピック: Math, Binary Search, Newton's Method
- 元の問題: [https://leetcode.com/problems/sqrtx/](https://leetcode.com/problems/sqrtx/)
- 自分の解答を実行: `./run.sh 69`（`Solution.java`）
- 解答を実行: `./run.sh 69 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

0 以上の整数 `x` が与えられます。**`x` の平方根を、小数点以下を切り捨てた整数** を返してください。返す整数も **0 以上** でなければなりません。

組み込みの累乗関数や累乗演算子は **使ってはいけません**。

- たとえば C++ の `pow(x, 0.5)` や Python の `x ** 0.5` は使用禁止です。

**例1:**

- 入力: `x = 4`
- 出力: `2`
- 説明: 4 の平方根は 2 なので、2 を返します。

**例2:**

- 入力: `x = 8`
- 出力: `2`
- 説明: 8 の平方根は 2.82842... で、小数点以下を切り捨てると 2 になるので、2 を返します。

**制約:**

- `0 <= x <= 2^31 - 1`

## English (original)

Given a non-negative integer `x`, return *the square root of* `x`* rounded down to the nearest integer*. The returned integer should be **non-negative** as well.

You **must not use** any built-in exponent function or operator.

- For example, do not use `pow(x, 0.5)` in c++ or `x ** 0.5` in python.

**Example 1:**

```
Input: x = 4
Output: 2
Explanation: The square root of 4 is 2, so we return 2.
```

**Example 2:**

```
Input: x = 8
Output: 2
Explanation: The square root of 8 is 2.82842..., and since we round it down to the nearest integer, 2 is returned.
```

**Constraints:**

- `0 <= x <= 2^31 - 1`
