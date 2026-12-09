# 26. Remove Duplicates from Sorted Array

- 難易度: Easy
- トピック: Array, Two Pointers
- 元の問題: [https://leetcode.com/problems/remove-duplicates-from-sorted-array/](https://leetcode.com/problems/remove-duplicates-from-sorted-array/)
- 自分の解答を実行: `./run.sh 26`（`Solution.java`）
- 解答を実行: `./run.sh 26 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

整数配列 `nums` が **非減少順**（小さい順。ただし同じ値が続いてもよい）に並んで与えられます。`nums` に含まれる異なる値の個数を `k` とします。

やることは次の2つです:

- `nums` を **in-place**（新しい配列を作らず、渡された配列そのものを書き換えること）で変更し、先頭の `k` 個の要素に、それぞれの異なる値がちょうど1回ずつ、小さい順に並ぶようにする。
- `k` を返す。

チェックされるのは `nums` の先頭 `k` 個だけです。残りの要素はどんな値でもかまいませんし、配列の長さを変える必要もありません。

**カスタムジャッジ（採点方法）:**

あなたの解答は次のコードでテストされます:

```
int[] nums = [...]; // 入力配列
int[] expectedNums = [...]; // 正しい長さを持つ期待される答え

int k = removeDuplicates(nums); // あなたの実装を呼び出す

assert k == expectedNums.length;
for (int i = 0; i < k; i++) {
    assert nums[i] == expectedNums[i];
}
```

すべての assert が通れば、解答は **正解（accepted）** になります。

**例1:**

- 入力: `nums = [1,1,2]`
- 出力: `2, nums = [1,2,_]`
- 説明: 関数は `k = 2` を返し、`nums` の先頭2つの要素はそれぞれ `1` と `2` になっている必要があります。返した `k` 個より後ろに何が残っていてもかまいません（そのため `_` で表しています）。

**例2:**

- 入力: `nums = [0,0,1,1,1,2,2,3,3,4]`
- 出力: `5, nums = [0,1,2,3,4,_,_,_,_,_]`
- 説明: 関数は `k = 5` を返し、`nums` の先頭5つの要素はそれぞれ `0`, `1`, `2`, `3`, `4` になっている必要があります。返した `k` 個より後ろに何が残っていてもかまいません（そのため `_` で表しています）。

**制約:**

- `1 <= nums.length <= 3 * 10^4`
- `-100 <= nums[i] <= 100`
- `nums` は **非減少順** に並んでいる。

## English (original)

You are given an integer array `nums` sorted in **non-decreasing order**. Let `k` be the number of distinct elements in `nums`.

Your task is to:

- Modify `nums` **in-place** so that its first `k` elements contain each distinct value exactly once, in sorted order.
- Return `k`.

Only the first `k` elements of `nums` are checked. The remaining elements can have any value, and you do not need to change the length of the array.

**Custom Judge:**

The judge will test your solution with the following code:

```
int[] nums = [...]; // Input array
int[] expectedNums = [...]; // The expected answer with correct length

int k = removeDuplicates(nums); // Calls your implementation

assert k == expectedNums.length;
for (int i = 0; i < k; i++) {
    assert nums[i] == expectedNums[i];
}
```

If all assertions pass, then your solution will be **accepted**.

**Example 1:**

```
Input: nums = [1,1,2]
Output: 2, nums = [1,2,_]
Explanation: Your function should return k = 2, with the first two elements of nums being 1 and 2 respectively.
It does not matter what you leave beyond the returned k (hence they are underscores).
```

**Example 2:**

```
Input: nums = [0,0,1,1,1,2,2,3,3,4]
Output: 5, nums = [0,1,2,3,4,_,_,_,_,_]
Explanation: Your function should return k = 5, with the first five elements of nums being 0, 1, 2, 3, and 4 respectively.
It does not matter what you leave beyond the returned k (hence they are underscores).
```

**Constraints:**

- `1 <= nums.length <= 3 * 10^4`
- `-100 <= nums[i] <= 100`
- `nums` is sorted in **non-decreasing** order.
