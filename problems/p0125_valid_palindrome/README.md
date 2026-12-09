# 125. Valid Palindrome

- 難易度: Easy
- トピック: Two Pointers, String
- 元の問題: [https://leetcode.com/problems/valid-palindrome/](https://leetcode.com/problems/valid-palindrome/)
- 自分の解答を実行: `./run.sh 125`（`Solution.java`）
- 解答を実行: `./run.sh 125 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

ある語句について、大文字をすべて小文字に変換し、英数字以外の文字をすべて取り除いたあと、前から読んでも後ろから読んでも同じになるとき、その語句は **回文** であるといいます。英数字とは、英字（アルファベット）と数字のことです。

文字列 `s` が与えられるので、それが **回文** なら `true` を、そうでなければ `false` を返してください。

**例1:**

- 入力: `s = "A man, a plan, a canal: Panama"`
- 出力: `true`
- 説明: `"amanaplanacanalpanama"` は回文です。

**例2:**

- 入力: `s = "race a car"`
- 出力: `false`
- 説明: `"raceacar"` は回文ではありません。

**例3:**

- 入力: `s = " "`
- 出力: `true`
- 説明: 英数字以外を取り除くと `s` は空文字列 `""` になります。空文字列は前から読んでも後ろから読んでも同じなので、回文です。

**制約:**

- `1 <= s.length <= 2 * 10^5`
- `s` は表示可能な ASCII 文字（半角の英数字・記号・空白）だけからなる。

## English (original)

A phrase is a **palindrome** if, after converting all uppercase letters into lowercase letters and removing all non-alphanumeric characters, it reads the same forward and backward. Alphanumeric characters include letters and numbers.

Given a string `s`, return `true`* if it is a **palindrome**, or* `false`* otherwise*.

**Example 1:**

```
Input: s = "A man, a plan, a canal: Panama"
Output: true
Explanation: "amanaplanacanalpanama" is a palindrome.
```

**Example 2:**

```
Input: s = "race a car"
Output: false
Explanation: "raceacar" is not a palindrome.
```

**Example 3:**

```
Input: s = " "
Output: true
Explanation: s is an empty string "" after removing non-alphanumeric characters.
Since an empty string reads the same forward and backward, it is a palindrome.
```

**Constraints:**

- `1 <= s.length <= 2 * 10^5`
- `s` consists only of printable ASCII characters.
