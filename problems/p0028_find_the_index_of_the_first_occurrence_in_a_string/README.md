# 28. Find the Index of the First Occurrence in a String

- 難易度: Easy
- トピック: Two Pointers, String, String Matching, Z Algorithm, Knuth–Morris–Pratt Algorithm, Boyer–Moore String-Search Algorithm
- 元の問題: [https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/)
- 自分の解答を実行: `./run.sh 28`（`Solution.java`）
- 解答を実行: `./run.sh 28 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

2つの文字列 `needle`（探す文字列）と `haystack`（探される文字列）が与えられます。`haystack` の中で `needle` が **最初に現れる位置の添字（インデックス）** を返してください。`needle` が `haystack` に含まれていない場合は `-1` を返してください。

（needle は「針」、haystack は「干し草の山」で、「干し草の山から針を探す」という英語の言い回しに由来する名前です。）

**例1:**

- 入力: `haystack = "sadbutsad", needle = "sad"`
- 出力: `0`
- 説明: `"sad"` は添字 0 と 6 に現れます。最初に現れるのは添字 0 なので、0 を返します。

**例2:**

- 入力: `haystack = "leetcode", needle = "leeto"`
- 出力: `-1`
- 説明: `"leeto"` は `"leetcode"` の中に現れないので、-1 を返します。

**制約:**

- `1 <= haystack.length, needle.length <= 10^4`
- `haystack` と `needle` は英小文字のみからなる。

## English (original)

Given two strings `needle` and `haystack`, return the index of the first occurrence of `needle` in `haystack`, or `-1` if `needle` is not part of `haystack`.

**Example 1:**

```
Input: haystack = "sadbutsad", needle = "sad"
Output: 0
Explanation: "sad" occurs at index 0 and 6.
The first occurrence is at index 0, so we return 0.
```

**Example 2:**

```
Input: haystack = "leetcode", needle = "leeto"
Output: -1
Explanation: "leeto" did not occur in "leetcode", so we return -1.
```

**Constraints:**

- `1 <= haystack.length, needle.length <= 10^4`
- `haystack` and `needle` consist of only lowercase English characters.
