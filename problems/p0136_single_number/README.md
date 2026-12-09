# 136. Single Number

- 難易度: Easy
- トピック: Array, Bit Manipulation
- 元の問題: [https://leetcode.com/problems/single-number/](https://leetcode.com/problems/single-number/)
- 自分の解答を実行: `./run.sh 136`（`Solution.java`）
- 解答を実行: `./run.sh 136 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

**空でない** 整数配列 `nums` が与えられます。1つの要素を除いて、すべての要素はちょうど *2回* ずつ現れます。1回しか現れないその要素を見つけてください。

時間計算量は線形（`O(n)`）、追加で使うメモリは定数（`O(1)`）だけの解法を実装する必要があります。

**例1:**

- 入力: `nums = [2,2,1]`
- 出力: `1`

**例2:**

- 入力: `nums = [4,1,2,1,2]`
- 出力: `4`

**例3:**

- 入力: `nums = [1]`
- 出力: `1`

**制約:**

- `1 <= nums.length <= 3 * 10^4`
- `-3 * 10^4 <= nums[i] <= 3 * 10^4`
- 配列の各要素は2回ずつ現れるが、1つの要素だけは1回しか現れない。

## English (original)

Given a **non-empty** array of integers `nums`, every element appears *twice* except for one. Find that single one.

You must implement a solution with a linear runtime complexity and use only constant extra space.

**Example 1:**

**Input:** nums = [2,2,1]

**Output:** 1

**Example 2:**

**Input:** nums = [4,1,2,1,2]

**Output:** 4

**Example 3:**

**Input:** nums = [1]

**Output:** 1

**Constraints:**

- `1 <= nums.length <= 3 * 10^4`
- `-3 * 10^4 <= nums[i] <= 3 * 10^4`
- Each element in the array appears twice except for one element which appears only once.
