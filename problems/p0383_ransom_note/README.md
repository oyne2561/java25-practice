# 383. Ransom Note

- 難易度: Easy
- トピック: Hash Table, String, Counting
- 元の問題: [https://leetcode.com/problems/ransom-note/](https://leetcode.com/problems/ransom-note/)
- 自分の解答を実行: `./run.sh 383`（`Solution.java`）
- 解答を実行: `./run.sh 383 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

2つの文字列 `ransomNote`（脅迫状）と `magazine`（雑誌）が与えられます。`magazine` の文字を使って `ransomNote` を作れるなら `true` を、作れないなら `false` を返してください。

`magazine` の各文字は、`ransomNote` の中で **1回しか使えません**。

（雑誌から文字を切り抜いて脅迫状を作る場面をイメージした問題です。）

**例1:**

- 入力: `ransomNote = "a", magazine = "b"`
- 出力: `false`

**例2:**

- 入力: `ransomNote = "aa", magazine = "ab"`
- 出力: `false`

**例3:**

- 入力: `ransomNote = "aa", magazine = "aab"`
- 出力: `true`

**制約:**

- `1 <= ransomNote.length, magazine.length <= 10^5`
- `ransomNote` と `magazine` は英小文字からなる。

## English (original)

Given two strings `ransomNote` and `magazine`, return `true`* if* `ransomNote`* can be constructed by using the letters from* `magazine`* and* `false`* otherwise*.

Each letter in `magazine` can only be used once in `ransomNote`.

**Example 1:**

```
Input: ransomNote = "a", magazine = "b"
Output: false
```
**Example 2:**

```
Input: ransomNote = "aa", magazine = "ab"
Output: false
```
**Example 3:**

```
Input: ransomNote = "aa", magazine = "aab"
Output: true
```

**Constraints:**

- `1 <= ransomNote.length, magazine.length <= 10^5`
- `ransomNote` and `magazine` consist of lowercase English letters.
