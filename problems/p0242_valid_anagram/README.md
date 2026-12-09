# 242. Valid Anagram

- 難易度: Easy
- トピック: Hash Table, String, Sorting
- 元の問題: [https://leetcode.com/problems/valid-anagram/](https://leetcode.com/problems/valid-anagram/)
- 自分の解答を実行: `./run.sh 242`（`Solution.java`）
- 解答を実行: `./run.sh 242 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

2つの文字列 `s` と `t` が与えられます。`t` が `s` の **アナグラム**（文字の並びを入れ替えて作った言葉。使う文字の種類と個数がまったく同じもの）であれば `true` を、そうでなければ `false` を返してください。

**例1:**

- 入力: `s = "anagram", t = "nagaram"`
- 出力: `true`

**例2:**

- 入力: `s = "rat", t = "car"`
- 出力: `false`

**制約:**

- `1 <= s.length, t.length <= 5 * 10^4`
- `s` と `t` は英小文字からなる。

**発展（Follow-up）:** 入力に Unicode 文字（日本語や絵文字など、英小文字以外のあらゆる文字）が含まれる場合はどうしますか？ その場合に対応できるよう、解法をどう変えればよいでしょうか？

## English (original)

Given two strings `s` and `t`, return `true` if `t` is an anagram of `s`, and `false` otherwise.

**Example 1:**

**Input:** s = "anagram", t = "nagaram"

**Output:** true

**Example 2:**

**Input:** s = "rat", t = "car"

**Output:** false

**Constraints:**

- `1 <= s.length, t.length <= 5 * 10^4`
- `s` and `t` consist of lowercase English letters.

**Follow up:** What if the inputs contain Unicode characters? How would you adapt your solution to such a case?
