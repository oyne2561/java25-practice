# 205. Isomorphic Strings

- 難易度: Easy
- トピック: Hash Table, String
- 元の問題: [https://leetcode.com/problems/isomorphic-strings/](https://leetcode.com/problems/isomorphic-strings/)
- 自分の解答を実行: `./run.sh 205`（`Solution.java`）
- 解答を実行: `./run.sh 205 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

2つの文字列 `s` と `t` が与えられるので、それらが **同型（isomorphic）** かどうかを判定してください。

`s` の文字を置き換えて `t` を作れるとき、2つの文字列 `s` と `t` は同型であるといいます。

ある文字を置き換えるときは、その文字が現れる **すべての場所** を同じ別の文字に置き換えなければならず、文字の並び順は保たれます。また、**異なる2つの文字を同じ文字に対応させることはできません**。ただし、ある文字を自分自身に対応させる（置き換えない）のはかまいません。

**例1:**

- 入力: `s = "egg", t = "add"`
- 出力: `true`
- 説明: 次のように対応させると、`s` と `t` を同じにできます。
  - `'e'` を `'a'` に対応させる。
  - `'g'` を `'d'` に対応させる。

**例2:**

- 入力: `s = "f11", t = "b23"`
- 出力: `false`
- 説明: `'1'` を `'2'` と `'3'` の両方に対応させる必要があるので、`s` と `t` を同じにすることはできません。

**例3:**

- 入力: `s = "paper", t = "title"`
- 出力: `true`

**制約:**

- `1 <= s.length <= 5 * 10^4`
- `t.length == s.length`
- `s` と `t` は任意の有効な ASCII 文字からなる。

## English (original)

Given two strings `s` and `t`, *determine if they are isomorphic*.

Two strings `s` and `t` are isomorphic if the characters in `s` can be replaced to get `t`.

All occurrences of a character must be replaced with another character while preserving the order of characters. No two characters may map to the same character, but a character may map to itself.

**Example 1:**

**Input:** s = "egg", t = "add"

**Output:** true

**Explanation:**

The strings `s` and `t` can be made identical by:

- Mapping `'e'` to `'a'`.
- Mapping `'g'` to `'d'`.

**Example 2:**

**Input:** s = "f11", t = "b23"

**Output:** false

**Explanation:**

The strings `s` and `t` can not be made identical as `'1'` needs to be mapped to both `'2'` and `'3'`.

**Example 3:**

**Input:** s = "paper", t = "title"

**Output:** true

**Constraints:**

- `1 <= s.length <= 5 * 10^4`
- `t.length == s.length`
- `s` and `t` consist of any valid ascii character.
