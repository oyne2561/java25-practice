# 35. Search Insert Position

- 難易度: Easy
- トピック: Array, Binary Search
- 元の問題: [https://leetcode.com/problems/search-insert-position/](https://leetcode.com/problems/search-insert-position/)
- 自分の解答を実行: `./run.sh 35`（`Solution.java`）
- 解答を実行: `./run.sh 35 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

互いに異なる整数がソートされて並んだ配列と、目標値 `target` が与えられます。`target` が配列の中にあればその添字（インデックス）を返してください。なければ、順番を崩さないように `target` を挿入するとしたら入る位置の添字を返してください。

時間計算量が `O(log n)` のアルゴリズムで解く必要があります。

**例1:**

- 入力: `nums = [1,3,5,6], target = 5`
- 出力: `2`

**例2:**

- 入力: `nums = [1,3,5,6], target = 2`
- 出力: `1`

**例3:**

- 入力: `nums = [1,3,5,6], target = 7`
- 出力: `4`

**制約:**

- `1 <= nums.length <= 10^4`
- `-10^4 <= nums[i] <= 10^4`
- `nums` は **互いに異なる** 値が **昇順**（小さい順）に並んでいる。
- `-10^4 <= target <= 10^4`

## English (original)

Given a sorted array of distinct integers and a target value, return the index if the target is found. If not, return the index where it would be if it were inserted in order.

You must write an algorithm with `O(log n)` runtime complexity.

**Example 1:**

```
Input: nums = [1,3,5,6], target = 5
Output: 2
```

**Example 2:**

```
Input: nums = [1,3,5,6], target = 2
Output: 1
```

**Example 3:**

```
Input: nums = [1,3,5,6], target = 7
Output: 4
```

**Constraints:**

- `1 <= nums.length <= 10^4`
- `-10^4 <= nums[i] <= 10^4`
- `nums` contains **distinct** values sorted in **ascending** order.
- `-10^4 <= target <= 10^4`
