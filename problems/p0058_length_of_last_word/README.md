# 58. Length of Last Word

- 難易度: Easy
- トピック: String
- 元の問題: [https://leetcode.com/problems/length-of-last-word/](https://leetcode.com/problems/length-of-last-word/)
- 自分の解答を実行: `./run.sh 58`（`Solution.java`）
- 解答を実行: `./run.sh 58 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

単語と空白からなる文字列 `s` が与えられます。文字列の中の **最後の** 単語の長さを返してください。

ここで **単語** とは、空白以外の文字だけでできた部分文字列のうち、それ以上左右に伸ばせないもの（前後が空白か文字列の端になっているもの）を指します。

**例1:**

- 入力: `s = "Hello World"`
- 出力: `5`
- 説明: 最後の単語は `"World"` で、長さは 5 です。

**例2:**

- 入力: `s = "   fly me   to   the moon  "`
- 出力: `4`
- 説明: 最後の単語は `"moon"` で、長さは 4 です。

**例3:**

- 入力: `s = "luffy is still joyboy"`
- 出力: `6`
- 説明: 最後の単語は `"joyboy"` で、長さは 6 です。

**制約:**

- `1 <= s.length <= 10^4`
- `s` は英字と空白 `' '` だけからなる。
- `s` には少なくとも1つの単語が含まれる。

## English (original)

Given a string `s` consisting of words and spaces, return *the length of the **last** word in the string.*

A **word** is a maximal substring consisting of non-space characters only.

**Example 1:**

```
Input: s = "Hello World"
Output: 5
Explanation: The last word is "World" with length 5.
```

**Example 2:**

```
Input: s = "   fly me   to   the moon  "
Output: 4
Explanation: The last word is "moon" with length 4.
```

**Example 3:**

```
Input: s = "luffy is still joyboy"
Output: 6
Explanation: The last word is "joyboy" with length 6.
```

**Constraints:**

- `1 <= s.length <= 10^4`
- `s` consists of only English letters and spaces `' '`.
- There will be at least one word in `s`.
