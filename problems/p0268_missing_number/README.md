# 268. Missing Number

- 難易度: Easy
- トピック: Array, Hash Table, Math, Binary Search, Bit Manipulation, Sorting
- 元の問題: [https://leetcode.com/problems/missing-number/](https://leetcode.com/problems/missing-number/)
- 自分の解答を実行: `./run.sh 268`（`Solution.java`）
- 解答を実行: `./run.sh 268 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

範囲 `[0, n]`（0 以上 n 以下）の中から選んだ、互いに異なる `n` 個の数が入った配列 `nums` が与えられます。この範囲の数のうち、**配列に入っていない唯一の数** を返してください。

**例1:**

- 入力: `nums = [3,0,1]`
- 出力: `2`
- 説明: 数が3つあるので `n = 3` で、すべての数は範囲 `[0,3]` に入っています。`nums` に現れないので、2 がこの範囲で欠けている数です。

**例2:**

- 入力: `nums = [0,1]`
- 出力: `2`
- 説明: 数が2つあるので `n = 2` で、すべての数は範囲 `[0,2]` に入っています。`nums` に現れないので、2 がこの範囲で欠けている数です。

**例3:**

- 入力: `nums = [9,6,4,2,3,5,7,0,1]`
- 出力: `8`
- 説明: 数が9つあるので `n = 9` で、すべての数は範囲 `[0,9]` に入っています。`nums` に現れないので、8 がこの範囲で欠けている数です。

**制約:**

- `n == nums.length`
- `1 <= n <= 10^4`
- `0 <= nums[i] <= n`
- `nums` の数はすべて **互いに異なる**。

**発展（Follow-up）:** 追加の空間計算量 `O(1)`、時間計算量 `O(n)` で解けますか？

## English (original)

Given an array `nums` containing `n` distinct numbers in the range `[0, n]`, return *the only number in the range that is missing from the array.*

**Example 1:**

**Input:** nums = [3,0,1]

**Output:** 2

**Explanation:**

`n = 3` since there are 3 numbers, so all numbers are in the range `[0,3]`. 2 is the missing number in the range since it does not appear in `nums`.

**Example 2:**

**Input:** nums = [0,1]

**Output:** 2

**Explanation:**

`n = 2` since there are 2 numbers, so all numbers are in the range `[0,2]`. 2 is the missing number in the range since it does not appear in `nums`.

**Example 3:**

**Input:** nums = [9,6,4,2,3,5,7,0,1]

**Output:** 8

**Explanation:**

`n = 9` since there are 9 numbers, so all numbers are in the range `[0,9]`. 8 is the missing number in the range since it does not appear in `nums`.

**Constraints:**

- `n == nums.length`
- `1 <= n <= 10^4`
- `0 <= nums[i] <= n`
- All the numbers of `nums` are **unique**.

**Follow up:** Could you implement a solution using only `O(1)` extra space complexity and `O(n)` runtime complexity?
