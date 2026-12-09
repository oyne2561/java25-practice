# 387. First Unique Character in a String

- 難易度: Easy
- トピック: Hash Table, String, Queue, Counting
- 元の問題: [https://leetcode.com/problems/first-unique-character-in-a-string/](https://leetcode.com/problems/first-unique-character-in-a-string/)
- 自分の解答を実行: `./run.sh 387`（`Solution.java`）
- 解答を実行: `./run.sh 387 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

文字列 `s` が与えられます。その中で **最初に現れる「繰り返されない文字」**（文字列中に1回しか出てこない文字）を見つけ、その添字（インデックス）を返してください。そのような文字が **存在しない** 場合は `-1` を返してください。

**例1:**

- 入力: `s = "leetcode"`
- 出力: `0`
- 説明: 添字 0 の文字 `'l'` は、他のどの位置にも現れない最初の文字です。

**例2:**

- 入力: `s = "loveleetcode"`
- 出力: `2`

**例3:**

- 入力: `s = "aabb"`
- 出力: `-1`

**制約:**

- `1 <= s.length <= 10^5`
- `s` は英小文字のみからなる。

## English (original)

Given a string `s`, find the **first** non-repeating character in it and return its index. If it **does not** exist, return `-1`.

**Example 1:**

**Input:** s = "leetcode"

**Output:** 0

**Explanation:**

The character `'l'` at index 0 is the first character that does not occur at any other index.

**Example 2:**

**Input:** s = "loveleetcode"

**Output:** 2

**Example 3:**

**Input:** s = "aabb"

**Output:** -1

**Constraints:**

- `1 <= s.length <= 10^5`
- `s` consists of only lowercase English letters.
