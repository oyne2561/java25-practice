# 344. Reverse String

- 難易度: Easy
- トピック: Two Pointers, String
- 元の問題: [https://leetcode.com/problems/reverse-string/](https://leetcode.com/problems/reverse-string/)
- 自分の解答を実行: `./run.sh 344`（`Solution.java`）
- 解答を実行: `./run.sh 344 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

文字列を反転する関数を書いてください。入力の文字列は文字の配列 `s` として与えられます。

入力された配列を **in-place（その場で）**、つまり別の配列を作らずに直接書き換えて反転してください。使ってよい追加メモリは `O(1)`（入力の大きさに関係なく一定量）までです。

**例1:**

- 入力: `s = ["h","e","l","l","o"]`
- 出力: `["o","l","l","e","h"]`

**例2:**

- 入力: `s = ["H","a","n","n","a","h"]`
- 出力: `["h","a","n","n","a","H"]`

**制約:**

- `1 <= s.length <= 10^5`
- `s[i]` は表示可能な ASCII 文字（半角の英数字・記号・空白）である。

## English (original)

Write a function that reverses a string. The input string is given as an array of characters `s`.

You must do this by modifying the input array in-place with `O(1)` extra memory.

**Example 1:**

```
Input: s = ["h","e","l","l","o"]
Output: ["o","l","l","e","h"]
```
**Example 2:**

```
Input: s = ["H","a","n","n","a","h"]
Output: ["h","a","n","n","a","H"]
```

**Constraints:**

- `1 <= s.length <= 10^5`
- `s[i]` is a printable ascii character.
