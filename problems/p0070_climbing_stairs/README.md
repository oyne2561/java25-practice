# 70. Climbing Stairs

- 難易度: Easy
- トピック: Math, Dynamic Programming, Memoization
- 元の問題: [https://leetcode.com/problems/climbing-stairs/](https://leetcode.com/problems/climbing-stairs/)
- 自分の解答を実行: `./run.sh 70`（`Solution.java`）
- 解答を実行: `./run.sh 70 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

あなたは階段を上っています。頂上にたどり着くには `n` 段上る必要があります。

1回に `1` 段か `2` 段のどちらかを上れます。頂上までの上り方は何通りありますか？

**例1:**

- 入力: `n = 2`
- 出力: `2`
- 説明: 頂上までの上り方は次の2通りです。
  1. 1段 + 1段
  2. 2段

**例2:**

- 入力: `n = 3`
- 出力: `3`
- 説明: 頂上までの上り方は次の3通りです。
  1. 1段 + 1段 + 1段
  2. 1段 + 2段
  3. 2段 + 1段

**制約:**

- `1 <= n <= 45`

## English (original)

You are climbing a staircase. It takes `n` steps to reach the top.

Each time you can either climb `1` or `2` steps. In how many distinct ways can you climb to the top?

**Example 1:**

```
Input: n = 2
Output: 2
Explanation: There are two ways to climb to the top.
1. 1 step + 1 step
2. 2 steps
```

**Example 2:**

```
Input: n = 3
Output: 3
Explanation: There are three ways to climb to the top.
1. 1 step + 1 step + 1 step
2. 1 step + 2 steps
3. 2 steps + 1 step
```

**Constraints:**

- `1 <= n <= 45`
