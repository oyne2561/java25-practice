# 350. Intersection of Two Arrays II

- 難易度: Easy
- トピック: Array, Hash Table, Two Pointers, Binary Search, Sorting
- 元の問題: [https://leetcode.com/problems/intersection-of-two-arrays-ii/](https://leetcode.com/problems/intersection-of-two-arrays-ii/)
- 自分の解答を実行: `./run.sh 350`（`Solution.java`）
- 解答を実行: `./run.sh 350 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

2つの整数配列 `nums1` と `nums2` が与えられます。**2つの配列の共通部分（intersection）を配列にして** 返してください。結果の各要素は、両方の配列に現れる回数（少ないほうの回数）だけ含めます。結果は **どの順番** で返してもかまいません。

**例1:**

- 入力: `nums1 = [1,2,2,1], nums2 = [2,2]`
- 出力: `[2,2]`

**例2:**

- 入力: `nums1 = [4,9,5], nums2 = [9,4,9,8,4]`
- 出力: `[4,9]`
- 説明: `[9,4]` も正解です。

**制約:**

- `1 <= nums1.length, nums2.length <= 1000`
- `0 <= nums1[i], nums2[i] <= 1000`

**発展（Follow-up）:**

- 与えられた配列がすでにソートされていたら、アルゴリズムをどう最適化しますか？
- `nums1` のサイズが `nums2` に比べて小さい場合、どのアルゴリズムがよいですか？
- `nums2` の要素がディスク上に保存されていて、メモリが限られているために全要素を一度にメモリに読み込めない場合はどうしますか？

## English (original)

Given two integer arrays `nums1` and `nums2`, return *an array of their intersection*. Each element in the result must appear as many times as it shows in both arrays and you may return the result in **any order**.

**Example 1:**

```
Input: nums1 = [1,2,2,1], nums2 = [2,2]
Output: [2,2]
```

**Example 2:**

```
Input: nums1 = [4,9,5], nums2 = [9,4,9,8,4]
Output: [4,9]
Explanation: [9,4] is also accepted.
```

**Constraints:**

- `1 <= nums1.length, nums2.length <= 1000`
- `0 <= nums1[i], nums2[i] <= 1000`

**Follow up:**

- What if the given array is already sorted? How would you optimize your algorithm?
- What if `nums1`'s size is small compared to `nums2`'s size? Which algorithm is better?
- What if elements of `nums2` are stored on disk, and the memory is limited such that you cannot load all elements into the memory at once?
