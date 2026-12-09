# 88. Merge Sorted Array

- 難易度: Easy
- トピック: Array, Two Pointers, Sorting
- 元の問題: [https://leetcode.com/problems/merge-sorted-array/](https://leetcode.com/problems/merge-sorted-array/)
- 自分の解答を実行: `./run.sh 88`（`Solution.java`）
- 解答を実行: `./run.sh 88 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

**非減少順**（小さい順。ただし同じ値が続いてもよい）に並んだ2つの整数配列 `nums1` と `nums2`、そしてそれぞれの要素数を表す2つの整数 `m` と `n` が与えられます。

`nums1` と `nums2` を **マージ（併合）** して、**非減少順** に並んだ1つの配列にしてください。

マージした結果は関数の返り値として返すのではなく、**配列 `nums1` の中に格納** してください。そのために `nums1` の長さは `m + n` になっています。先頭の `m` 個がマージ対象の要素で、末尾の `n` 個は `0` が入っているだけなので無視してかまいません。`nums2` の長さは `n` です。

**例1:**

- 入力: `nums1 = [1,2,3,0,0,0], m = 3, nums2 = [2,5,6], n = 3`
- 出力: `[1,2,2,3,5,6]`
- 説明: マージするのは `[1,2,3]` と `[2,5,6]` です。マージの結果は `[1,2,2,3,5,6]` です。このうち、1番目の `1`、2番目の `2`、4番目の `3`（原文で下線が引かれている要素）が `nums1` から来た要素です。

**例2:**

- 入力: `nums1 = [1], m = 1, nums2 = [], n = 0`
- 出力: `[1]`
- 説明: マージするのは `[1]` と `[]` です。マージの結果は `[1]` です。

**例3:**

- 入力: `nums1 = [0], m = 0, nums2 = [1], n = 1`
- 出力: `[1]`
- 説明: マージするのは `[]` と `[1]` です。マージの結果は `[1]` です。`m = 0` なので `nums1` には要素がありません。`0` が入っているのは、マージの結果が `nums1` に収まるようにするためだけです。

**制約:**

- `nums1.length == m + n`
- `nums2.length == n`
- `0 <= m, n <= 200`
- `1 <= m + n <= 200`
- `-10^9 <= nums1[i], nums2[j] <= 10^9`

**発展（Follow-up）:** 時間 `O(m + n)` で動くアルゴリズムを考えられますか？

## English (original)

You are given two integer arrays `nums1` and `nums2`, sorted in **non-decreasing order**, and two integers `m` and `n`, representing the number of elements in `nums1` and `nums2` respectively.

**Merge** `nums1` and `nums2` into a single array sorted in **non-decreasing order**.

The final sorted array should not be returned by the function, but instead be *stored inside the array* `nums1`. To accommodate this, `nums1` has a length of `m + n`, where the first `m` elements denote the elements that should be merged, and the last `n` elements are set to `0` and should be ignored. `nums2` has a length of `n`.

**Example 1:**

```
Input: nums1 = [1,2,3,0,0,0], m = 3, nums2 = [2,5,6], n = 3
Output: [1,2,2,3,5,6]
Explanation: The arrays we are merging are [1,2,3] and [2,5,6].
The result of the merge is [1̲,2̲,2,3̲,5,6] with the underlined elements coming from nums1.
```

**Example 2:**

```
Input: nums1 = [1], m = 1, nums2 = [], n = 0
Output: [1]
Explanation: The arrays we are merging are [1] and [].
The result of the merge is [1].
```

**Example 3:**

```
Input: nums1 = [0], m = 0, nums2 = [1], n = 1
Output: [1]
Explanation: The arrays we are merging are [] and [1].
The result of the merge is [1].
Note that because m = 0, there are no elements in nums1. The 0 is only there to ensure the merge result can fit in nums1.
```

**Constraints:**

- `nums1.length == m + n`
- `nums2.length == n`
- `0 <= m, n <= 200`
- `1 <= m + n <= 200`
- `-10^9 <= nums1[i], nums2[j] <= 10^9`

**Follow up:** Can you come up with an algorithm that runs in `O(m + n)` time?
