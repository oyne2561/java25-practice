# 14. Longest Common Prefix

- 難易度: Easy
- トピック: Array, String, Trie
- 元の問題: [https://leetcode.com/problems/longest-common-prefix/](https://leetcode.com/problems/longest-common-prefix/)
- 自分の解答を実行: `./run.sh 14`（`Solution.java`）
- 解答を実行: `./run.sh 14 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

文字列の配列が与えられるので、すべての文字列に共通する **最長の接頭辞（先頭部分）** を求める関数を書いてください。

共通の接頭辞がない場合は、空文字列 `""` を返してください。

**例1:**

- 入力: `strs = ["flower","flow","flight"]`
- 出力: `"fl"`

**例2:**

- 入力: `strs = ["dog","racecar","car"]`
- 出力: `""`
- 説明: 入力された文字列に共通する接頭辞はありません。

**制約:**

- `1 <= strs.length <= 200`
- `0 <= strs[i].length <= 200`
- `strs[i]` は、空でなければ英小文字のみからなる。

## English (original)

Write a function to find the longest common prefix string amongst an array of strings.

If there is no common prefix, return an empty string `""`.

**Example 1:**

```
Input: strs = ["flower","flow","flight"]
Output: "fl"
```

**Example 2:**

```
Input: strs = ["dog","racecar","car"]
Output: ""
Explanation: There is no common prefix among the input strings.
```

**Constraints:**

- `1 <= strs.length <= 200`
- `0 <= strs[i].length <= 200`
- `strs[i]` consists of only lowercase English letters if it is non-empty.
