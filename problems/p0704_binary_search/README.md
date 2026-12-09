# 704. Binary Search

- 難易度: Easy
- トピック: Array, Binary Search
- 元の問題: [https://leetcode.com/problems/binary-search/](https://leetcode.com/problems/binary-search/)
- 自分の解答を実行: `./run.sh 704`（`Solution.java`）
- 解答を実行: `./run.sh 704 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

昇順（小さい順）に並んだ整数配列 `nums` と整数 `target` が与えられます。`nums` の中から `target` を探す関数を書いてください。`target` があればその添字（インデックス）を、なければ `-1` を返してください。

時間計算量が `O(log n)` のアルゴリズムで解く必要があります。

**例1:**

- 入力: `nums = [-1,0,3,5,9,12], target = 9`
- 出力: `4`
- 説明: 9 は `nums` の中にあり、その添字は 4 です。

**例2:**

- 入力: `nums = [-1,0,3,5,9,12], target = 2`
- 出力: `-1`
- 説明: 2 は `nums` の中にないので `-1` を返します。

**制約:**

- `1 <= nums.length <= 10^4`
- `-10^4 < nums[i], target < 10^4`
- `nums` の整数はすべて **互いに異なる**。
- `nums` は昇順に並んでいる。

## English (original)

Given an array of integers `nums` which is sorted in ascending order, and an integer `target`, write a function to search `target` in `nums`. If `target` exists, then return its index. Otherwise, return `-1`.

You must write an algorithm with `O(log n)` runtime complexity.

**Example 1:**

```
Input: nums = [-1,0,3,5,9,12], target = 9
Output: 4
Explanation: 9 exists in nums and its index is 4
```

**Example 2:**

```
Input: nums = [-1,0,3,5,9,12], target = 2
Output: -1
Explanation: 2 does not exist in nums so return -1
```

**Constraints:**

- `1 <= nums.length <= 10^4`
- `-10^4 < nums[i], target < 10^4`
- All the integers in `nums` are **unique**.
- `nums` is sorted in ascending order.
