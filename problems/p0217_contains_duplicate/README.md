# 217. Contains Duplicate

- 難易度: Easy
- トピック: Array, Hash Table, Sorting
- 元の問題: [https://leetcode.com/problems/contains-duplicate/](https://leetcode.com/problems/contains-duplicate/)
- 自分の解答を実行: `./run.sh 217`（`Solution.java`）
- 解答を実行: `./run.sh 217 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

整数配列 `nums` が与えられます。配列の中に **2回以上** 現れる値が1つでもあれば `true` を、すべての要素が互いに異なれば `false` を返してください。

**例1:**

- 入力: `nums = [1,2,3,1]`
- 出力: `true`
- 説明: 要素 `1` が添字 0 と 3 に現れています。

**例2:**

- 入力: `nums = [1,2,3,4]`
- 出力: `false`
- 説明: すべての要素が互いに異なります。

**例3:**

- 入力: `nums = [1,1,1,3,3,4,3,2,4,2]`
- 出力: `true`

**制約:**

- `1 <= nums.length <= 10^5`
- `-10^9 <= nums[i] <= 10^9`

## English (original)

Given an integer array `nums`, return `true` if any value appears **at least twice** in the array, and return `false` if every element is distinct.

**Example 1:**

**Input:** nums = [1,2,3,1]

**Output:** true

**Explanation:**

The element 1 occurs at the indices 0 and 3.

**Example 2:**

**Input:** nums = [1,2,3,4]

**Output:** false

**Explanation:**

All elements are distinct.

**Example 3:**

**Input:** nums = [1,1,1,3,3,4,3,2,4,2]

**Output:** true

**Constraints:**

- `1 <= nums.length <= 10^5`
- `-10^9 <= nums[i] <= 10^9`
