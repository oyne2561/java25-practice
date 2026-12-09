# 283. Move Zeroes

- 難易度: Easy
- トピック: Array, Two Pointers
- 元の問題: [https://leetcode.com/problems/move-zeroes/](https://leetcode.com/problems/move-zeroes/)
- 自分の解答を実行: `./run.sh 283`（`Solution.java`）
- 解答を実行: `./run.sh 283 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

整数配列 `nums` が与えられます。0 でない要素どうしの相対的な順番（並んでいる順序）を保ったまま、すべての `0` を配列の末尾に移動してください。

**注意:** 配列のコピーを作らずに、in-place（渡された配列そのものを書き換えること）で行う必要があります。

**例1:**

- 入力: `nums = [0,1,0,3,12]`
- 出力: `[1,3,12,0,0]`

**例2:**

- 入力: `nums = [0]`
- 出力: `[0]`

**制約:**

- `1 <= nums.length <= 10^4`
- `-2^31 <= nums[i] <= 2^31 - 1`

**発展（Follow-up）:** 操作の総回数をできるだけ少なくできますか？

## English (original)

Given an integer array `nums`, move all `0`'s to the end of it while maintaining the relative order of the non-zero elements.

**Note** that you must do this in-place without making a copy of the array.

**Example 1:**

```
Input: nums = [0,1,0,3,12]
Output: [1,3,12,0,0]
```
**Example 2:**

```
Input: nums = [0]
Output: [0]
```

**Constraints:**

- `1 <= nums.length <= 10^4`
- `-2^31 <= nums[i] <= 2^31 - 1`

**Follow up:** Could you minimize the total number of operations done?
