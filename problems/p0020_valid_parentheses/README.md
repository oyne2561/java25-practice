# 20. Valid Parentheses

- 難易度: Easy
- トピック: String, Stack, Bracket Sequences
- 元の問題: [https://leetcode.com/problems/valid-parentheses/](https://leetcode.com/problems/valid-parentheses/)
- 自分の解答を実行: `./run.sh 20`（`Solution.java`）
- 解答を実行: `./run.sh 20 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

`'('`, `')'`, `'{'`, `'}'`, `'['`, `']'` の文字だけを含む文字列 `s` が与えられます。この文字列が「正しいかっこの並び」かどうかを判定してください。

次の条件をすべて満たすとき、文字列は正しいとします。

1. 開きかっこは、同じ種類の閉じかっこで閉じられなければならない。
2. 開きかっこは、正しい順番で閉じられなければならない（後に開いたものから先に閉じる）。
3. どの閉じかっこにも、対応する同じ種類の開きかっこがある。

**例1:**

- 入力: `s = "()"`
- 出力: `true`

**例2:**

- 入力: `s = "()[]{}"`
- 出力: `true`

**例3:**

- 入力: `s = "(]"`
- 出力: `false`

**例4:**

- 入力: `s = "([])"`
- 出力: `true`

**例5:**

- 入力: `s = "([)]"`
- 出力: `false`

**制約:**

- `1 <= s.length <= 10^4`
- `s` はかっこ `'()[]{}'` だけからなる。

## English (original)

Given a string `s` containing just the characters `'('`, `')'`, `'{'`, `'}'`, `'['` and `']'`, determine if the input string is valid.

An input string is valid if:

1. Open brackets must be closed by the same type of brackets.
2. Open brackets must be closed in the correct order.
3. Every close bracket has a corresponding open bracket of the same type.

**Example 1:**

**Input:** s = "()"

**Output:** true

**Example 2:**

**Input:** s = "()[]{}"

**Output:** true

**Example 3:**

**Input:** s = "(]"

**Output:** false

**Example 4:**

**Input:** s = "([])"

**Output:** true

**Example 5:**

**Input:** s = "([)]"

**Output:** false

**Constraints:**

- `1 <= s.length <= 10^4`
- `s` consists of parentheses only `'()[]{}'`.
