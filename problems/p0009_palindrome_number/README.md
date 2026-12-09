# 9. Palindrome Number

- 難易度: Easy
- トピック: Math
- 元の問題: [https://leetcode.com/problems/palindrome-number/](https://leetcode.com/problems/palindrome-number/)
- 自分の解答を実行: `./run.sh 9`（`Solution.java`）
- 解答を実行: `./run.sh 9 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

整数 `x` が与えられます。`x` が **回文数**（左から読んでも右から読んでも同じになる数）なら `true` を、そうでなければ `false` を返してください。

**例1:**

- 入力: `x = 121`
- 出力: `true`
- 説明: 121 は左から読んでも右から読んでも 121 です。

**例2:**

- 入力: `x = -121`
- 出力: `false`
- 説明: 左から読むと -121 ですが、右から読むと 121- になります。したがって回文ではありません。

**例3:**

- 入力: `x = 10`
- 出力: `false`
- 説明: 右から読むと 01 になります。したがって回文ではありません。

**制約:**

- `-2^31 <= x <= 2^31 - 1`

**発展（Follow-up）:** 整数を文字列に変換せずに解けますか？

## English (original)

Given an integer `x`, return `true` if `x` is a **palindrome**, and `false` otherwise.

**Example 1:**

```
Input: x = 121
Output: true
Explanation: 121 reads as 121 from left to right and from right to left.
```

**Example 2:**

```
Input: x = -121
Output: false
Explanation: From left to right, it reads -121. From right to left, it becomes 121-. Therefore it is not a palindrome.
```

**Example 3:**

```
Input: x = 10
Output: false
Explanation: Reads 01 from right to left. Therefore it is not a palindrome.
```

**Constraints:**

- `-2^31 <= x <= 2^31 - 1`

**Follow up:** Could you solve it without converting the integer to a string?
