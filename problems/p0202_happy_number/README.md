# 202. Happy Number

- 難易度: Easy
- トピック: Hash Table, Math, Two Pointers, Floyd's Cycle Finding Algorithm
- 元の問題: [https://leetcode.com/problems/happy-number/](https://leetcode.com/problems/happy-number/)
- 自分の解答を実行: `./run.sh 202`（`Solution.java`）
- 解答を実行: `./run.sh 202 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

数 `n` が **ハッピー数** かどうかを判定するアルゴリズムを書いてください。

**ハッピー数** とは、次の手順で定義される数です。

- 任意の正の整数から始めて、その数を「**各桁の数字の2乗の和**」に置き換える。
- この操作を、数が 1 になる（1 になったらその後もずっと 1 のまま）か、1 を含まない **循環（ループ）に入って永遠に繰り返す** まで続ける。
- この手順が **1 で終わる** 数をハッピー数と呼ぶ。

`n` がハッピー数なら `true` を、そうでなければ `false` を返してください。

**例1:**

- 入力: `n = 19`
- 出力: `true`
- 説明:
  - `1^2 + 9^2 = 82`
  - `8^2 + 2^2 = 68`
  - `6^2 + 8^2 = 100`
  - `1^2 + 0^2 + 0^2 = 1`

**例2:**

- 入力: `n = 2`
- 出力: `false`

**制約:**

- `1 <= n <= 2^31 - 1`

## English (original)

Write an algorithm to determine if a number `n` is happy.

A **happy number** is a number defined by the following process:

- Starting with any positive integer, replace the number by the sum of the squares of its digits.
- Repeat the process until the number equals 1 (where it will stay), or it **loops endlessly in a cycle** which does not include 1.
- Those numbers for which this process **ends in 1** are happy.

Return `true` *if* `n` *is a happy number, and* `false` *if not*.

**Example 1:**

```
Input: n = 19
Output: true
Explanation:
1^2 + 9^2 = 82
8^2 + 2^2 = 68
6^2 + 8^2 = 100
1^2 + 0^2 + 0^2 = 1
```

**Example 2:**

```
Input: n = 2
Output: false
```

**Constraints:**

- `1 <= n <= 2^31 - 1`
