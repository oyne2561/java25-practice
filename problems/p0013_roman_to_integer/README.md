# 13. Roman to Integer

- 難易度: Easy
- トピック: Hash Table, Math, String
- 元の問題: [https://leetcode.com/problems/roman-to-integer/](https://leetcode.com/problems/roman-to-integer/)
- 自分の解答を実行: `./run.sh 13`（`Solution.java`）
- 解答を実行: `./run.sh 13 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

ローマ数字は `I`, `V`, `X`, `L`, `C`, `D`, `M` の7種類の記号で表されます。

```
記号         値
I             1
V             5
X             10
L             50
C             100
D             500
M             1000
```

たとえば `2` はローマ数字で `II` と書き、これは単に1を2つ足したものです。`12` は `XII` と書き、`X + II` です。`27` は `XXVII` と書き、`XX + V + II` です。

ローマ数字はふつう、左から右へ大きい記号から小さい記号の順に書きます。ただし4は `IIII` ではなく `IV` と書きます。5の前に1があるので、5から1を **引いて** 4を表すのです。9も同じ考え方で `IX` と書きます。このような「引き算」が使われるのは次の6通りです。

- `I` を `V`（5）と `X`（10）の前に置いて、4 と 9 を表す。
- `X` を `L`（50）と `C`（100）の前に置いて、40 と 90 を表す。
- `C` を `D`（500）と `M`（1000）の前に置いて、400 と 900 を表す。

ローマ数字が与えられるので、それを整数に変換してください。

**例1:**

- 入力: `s = "III"`
- 出力: `3`
- 説明: `III = 3` です。

**例2:**

- 入力: `s = "LVIII"`
- 出力: `58`
- 説明: `L = 50`, `V = 5`, `III = 3` です。

**例3:**

- 入力: `s = "MCMXCIV"`
- 出力: `1994`
- 説明: `M = 1000`, `CM = 900`, `XC = 90`, `IV = 4` です。

**制約:**

- `1 <= s.length <= 15`
- `s` は `('I', 'V', 'X', 'L', 'C', 'D', 'M')` の文字だけを含む。
- `s` は `[1, 3999]` の範囲の正しいローマ数字であることが **保証されている**。

## English (original)

Roman numerals are represented by seven different symbols: `I`, `V`, `X`, `L`, `C`, `D` and `M`.

```
Symbol       Value
I             1
V             5
X             10
L             50
C             100
D             500
M             1000
```

For example, `2` is written as `II` in Roman numeral, just two ones added together. `12` is written as `XII`, which is simply `X + II`. The number `27` is written as `XXVII`, which is `XX + V + II`.

Roman numerals are usually written largest to smallest from left to right. However, the numeral for four is not `IIII`. Instead, the number four is written as `IV`. Because the one is before the five we subtract it making four. The same principle applies to the number nine, which is written as `IX`. There are six instances where subtraction is used:

- `I` can be placed before `V` (5) and `X` (10) to make 4 and 9.
- `X` can be placed before `L` (50) and `C` (100) to make 40 and 90.
- `C` can be placed before `D` (500) and `M` (1000) to make 400 and 900.

Given a roman numeral, convert it to an integer.

**Example 1:**

```
Input: s = "III"
Output: 3
Explanation: III = 3.
```

**Example 2:**

```
Input: s = "LVIII"
Output: 58
Explanation: L = 50, V= 5, III = 3.
```

**Example 3:**

```
Input: s = "MCMXCIV"
Output: 1994
Explanation: M = 1000, CM = 900, XC = 90 and IV = 4.
```

**Constraints:**

- `1 <= s.length <= 15`
- `s` contains only the characters `('I', 'V', 'X', 'L', 'C', 'D', 'M')`.
- It is **guaranteed** that `s` is a valid roman numeral in the range `[1, 3999]`.
