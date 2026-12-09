# 171. Excel Sheet Column Number

- 難易度: Easy
- トピック: Math, String
- 元の問題: [https://leetcode.com/problems/excel-sheet-column-number/](https://leetcode.com/problems/excel-sheet-column-number/)
- 自分の解答を実行: `./run.sh 171`（`Solution.java`）
- 解答を実行: `./run.sh 171 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

Excel のシートに表示される列名（列のタイトル）を表す文字列 `columnTitle` が与えられます。それに対応する **列番号** を返してください。

例:

```
A -> 1
B -> 2
C -> 3
...
Z -> 26
AA -> 27
AB -> 28
...
```

**例1:**

- 入力: `columnTitle = "A"`
- 出力: `1`

**例2:**

- 入力: `columnTitle = "AB"`
- 出力: `28`

**例3:**

- 入力: `columnTitle = "ZY"`
- 出力: `701`

**制約:**

- `1 <= columnTitle.length <= 7`
- `columnTitle` は英大文字のみからなる。
- `columnTitle` は `["A", "FXSHRXW"]` の範囲にある（`"FXSHRXW"` は列番号 `2^31 - 1` に相当）。

## English (original)

Given a string `columnTitle` that represents the column title as appears in an Excel sheet, return *its corresponding column number*.

For example:

```
A -> 1
B -> 2
C -> 3
...
Z -> 26
AA -> 27
AB -> 28
...
```

**Example 1:**

```
Input: columnTitle = "A"
Output: 1
```

**Example 2:**

```
Input: columnTitle = "AB"
Output: 28
```

**Example 3:**

```
Input: columnTitle = "ZY"
Output: 701
```

**Constraints:**

- `1 <= columnTitle.length <= 7`
- `columnTitle` consists only of uppercase English letters.
- `columnTitle` is in the range `["A", "FXSHRXW"]`.
