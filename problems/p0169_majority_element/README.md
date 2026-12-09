# 169. Majority Element

- 難易度: Easy
- トピック: Array, Hash Table, Divide and Conquer, Sorting, Counting, Boyer–Moore Majority Vote Algorithm
- 元の問題: [https://leetcode.com/problems/majority-element/](https://leetcode.com/problems/majority-element/)
- 自分の解答を実行: `./run.sh 169`（`Solution.java`）
- 解答を実行: `./run.sh 169 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

サイズ `n` の配列 `nums` が与えられます。**過半数要素** を返してください。

過半数要素とは、`⌊n / 2⌋` 回（`n / 2` の小数点以下を切り捨てた値）より多く現れる要素のことです。過半数要素は必ず配列の中に存在すると考えてかまいません。

**例1:**

- 入力: `nums = [3,2,3]`
- 出力: `3`

**例2:**

- 入力: `nums = [2,2,1,1,1,2,2]`
- 出力: `2`

**制約:**

- `n == nums.length`
- `1 <= n <= 5 * 10^4`
- `-10^9 <= nums[i] <= 10^9`
- 入力は、過半数要素が必ず配列内に存在するように作られている。

**発展（Follow-up）:** 線形時間（`O(n)`）かつ `O(1)` の空間で解けますか？

## English (original)

Given an array `nums` of size `n`, return *the majority element*.

The majority element is the element that appears more than `⌊n / 2⌋` times. You may assume that the majority element always exists in the array.

**Example 1:**

```
Input: nums = [3,2,3]
Output: 3
```
**Example 2:**

```
Input: nums = [2,2,1,1,1,2,2]
Output: 2
```

**Constraints:**

- `n == nums.length`
- `1 <= n <= 5 * 10^4`
- `-10^9 <= nums[i] <= 10^9`
- The input is generated such that a majority element will exist in the array.

**Follow-up:** Could you solve the problem in linear time and in `O(1)` space?
