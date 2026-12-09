# 66. Plus One

- 難易度: Easy
- トピック: Array, Math
- 元の問題: [https://leetcode.com/problems/plus-one/](https://leetcode.com/problems/plus-one/)
- 自分の解答を実行: `./run.sh 66`（`Solution.java`）
- 解答を実行: `./run.sh 66 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

整数配列 `digits` で表された **大きな整数** が与えられます。`digits[i]` はその整数の `i` 番目の桁です。桁は左から右へ、上の位（最上位桁）から下の位（最下位桁）の順に並んでいます。この大きな整数には、先頭に余分な `0`（leading zero、例: `0123` の `0`）はありません。

この大きな整数に1を足し、**その結果を表す桁の配列** を返してください。

**例1:**

- 入力: `digits = [1,2,3]`
- 出力: `[1,2,4]`
- 説明: この配列は整数 123 を表します。1を足すと 123 + 1 = 124 です。最後の桁が9より小さいので、変わるのはその桁だけです。

**例2:**

- 入力: `digits = [4,3,2,1]`
- 出力: `[4,3,2,2]`
- 説明: この配列は整数 4321 を表します。1を足すと 4321 + 1 = 4322 です。上の位の桁はそのままです。

**例3:**

- 入力: `digits = [9,9,9,9]`
- 出力: `[1,0,0,0,0]`
- 説明: この配列は整数 9999 を表します。1を足すと 9999 + 1 = 10000 です。9 はすべて 0 になって1つ左へ繰り上がり、最後の繰り上がりで先頭に新しく 1 が付くので、結果は1桁長くなります。

**例4:**

- 入力: `digits = [9]`
- 出力: `[1,0]`
- 説明: この配列は整数 9 を表します。1を足すと 9 + 1 = 10 です。結果が入力より長くなる、いちばん小さいケースです。

**制約:**

- `1 <= digits.length <= 100`
- `0 <= digits[i] <= 9`
- `digits` の先頭に余分な `0` はない。

## English (original)

You are given a **large integer** represented as an integer array `digits`, where each `digits[i]` is the `i^th` digit of the integer. The digits are ordered from most significant to least significant in left-to-right order. The large integer does not contain any leading `0`'s.

Increment the large integer by one and return *the resulting array of digits*.

**Example 1:**

**Input:** digits = [1,2,3]

**Output:** [1,2,4]

**Explanation:**

The array represents the integer 123. Incrementing by one gives 123 + 1 = 124. The last digit is less than 9, so only it changes.

**Example 2:**

**Input:** digits = [4,3,2,1]

**Output:** [4,3,2,2]

**Explanation:**

The array represents the integer 4321. Incrementing by one gives 4321 + 1 = 4322. The leading digits are untouched.

**Example 3:**

**Input:** digits = [9,9,9,9]

**Output:** [1,0,0,0,0]

**Explanation:**

The array represents the integer 9999. Incrementing by one gives 9999 + 1 = 10000. Every 9 becomes 0 and carries one to the left, and the final carry adds a new leading 1, so the result is one digit longer.

**Example 4:**

**Input:** digits = [9]

**Output:** [1,0]

**Explanation:**

**​​​​​​​**The array represents the integer 9. Incrementing by one gives 9 + 1 = 10. This is the smallest case where the result is longer than the input.

**Constraints:**

- `1 <= digits.length <= 100`
- `0 <= digits[i] <= 9`
- `digits` does not contain any leading `0`'s.
