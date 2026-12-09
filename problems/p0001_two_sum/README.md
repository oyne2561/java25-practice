# 1. Two Sum

- 難易度: Easy
- トピック: Array, Hash Table
- 元の問題: [https://leetcode.com/problems/two-sum/](https://leetcode.com/problems/two-sum/)
- 自分の解答を実行: `./run.sh 1`（`Solution.java`）
- 解答を実行: `./run.sh 1 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

整数の配列 `nums` と整数 `target` が与えられます。足すと `target` になる **2つの数の添字（インデックス）** を返してください。

各入力には **答えがちょうど1つだけ** 存在すると考えてかまいません。また、**同じ要素を2回使ってはいけません**（同じ添字を2回選ぶのは禁止。値が同じでも添字が違う要素ならOK）。

答えの2つの添字はどの順番で返してもかまいません。

**例1:**

- 入力: `nums = [2,7,11,15], target = 9`
- 出力: `[0,1]`
- 説明: `nums[0] + nums[1] = 2 + 7 = 9` で target と等しいので、添字 `[0, 1]` を返します。

**例2:**

- 入力: `nums = [3,2,4], target = 6`
- 出力: `[1,2]`
- 説明: `nums[1] + nums[2] = 2 + 4 = 6` なので `[1, 2]` を返します。

**例3:**

- 入力: `nums = [3,3], target = 6`
- 出力: `[0,1]`
- 説明: `nums[0] + nums[1] = 3 + 3 = 6` なので `[0, 1]` を返します。

**制約:**

- `2 <= nums.length <= 10^4`
- `-10^9 <= nums[i] <= 10^9`
- `-10^9 <= target <= 10^9`
- **有効な答えは1つだけ存在する。**

**発展（Follow-up）:** 時間計算量が `O(n^2)` より小さいアルゴリズムを考えられますか？

## English (original)

You are given an array of integers `nums` and an integer `target`, return *indices of the two numbers such that they add up to `target`*.

You may assume that each input would have ***exactly* one solution**, and you may not use the *same* element twice.

You can return the answer in any order.

**Example 1:**

**Input:** `nums = [2,7,11,15], target = 9`

**Output:** `[0,1]`

**Explanation:**

The sum of `nums[0]` and `nums[1]` is `2 + 7 = 9`, which equals the target. Therefore, the indices `[0, 1]` are returned.

**Example 2:**

**Input:** `nums = [3,2,4], target = 6`

**Output:** `[1,2]`

**Explanation:**

The sum of `nums[1]` and `nums[2]` is `2 + 4 = 6`, which equals the target. Therefore, the indices `[1, 2]` are returned.

**Example 3:**

**Input:** `nums = [3,3], target = 6`

**Output:** `[0,1]`

**Explanation:**

The sum of `nums[0]` and `nums[1]` is `3 + 3 = 6`, which equals the target. Therefore, the indices `[0, 1]` are returned.

**Constraints:**

- `2 <= nums.length <= 10^4`
- `-10^9 <= nums[i] <= 10^9`
- `-10^9 <= target <= 10^9`
- **Only one valid answer exists.**

**Follow-up:** Can you come up with an algorithm that is less than `O(n^2)` time complexity?
