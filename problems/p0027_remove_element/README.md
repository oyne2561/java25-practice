# 27. Remove Element

- 難易度: Easy
- トピック: Array, Two Pointers
- 元の問題: [https://leetcode.com/problems/remove-element/](https://leetcode.com/problems/remove-element/)
- 自分の解答を実行: `./run.sh 27`（`Solution.java`）
- 解答を実行: `./run.sh 27 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

整数配列 `nums` と整数 `val` が与えられます。`nums` の中にある `val` をすべて **in-place**（新しい配列を作らず、渡された配列そのものを書き換えること）で取り除いてください。要素の順番は変わってもかまいません。そのうえで、**`nums` の中で `val` と等しくない要素の個数** を返してください。

`val` と等しくない要素の個数を `k` とします。正解とみなされるには、次のことをする必要があります:

- 配列 `nums` を書き換えて、先頭の `k` 個の要素が `val` と等しくない要素になるようにする。`nums` の残りの要素や、`nums` の長さは問われません。
- `k` を返す。

**カスタムジャッジ（採点方法）:**

あなたの解答は次のコードでテストされます:

```
int[] nums = [...]; // 入力配列
int val = ...; // 取り除く値
int[] expectedNums = [...]; // 正しい長さを持つ期待される答え。
                            // val と等しい値を含まず、ソートされている。

int k = removeElement(nums, val); // あなたの実装を呼び出す

assert k == expectedNums.length;
sort(nums, 0, k); // nums の先頭 k 個をソートする
for (int i = 0; i < actualLength; i++) {
    assert nums[i] == expectedNums[i];
}
```

すべての assert が通れば、解答は **正解（accepted）** になります。（先頭 `k` 個はソートしてから比べられるので、その中の並び順は自由です。）

**例1:**

- 入力: `nums = [3,2,2,3], val = 3`
- 出力: `2, nums = [2,2,_,_]`
- 説明: 関数は `k = 2` を返し、`nums` の先頭2つの要素はどちらも `2` になっている必要があります。返した `k` 個より後ろに何が残っていてもかまいません（そのため `_` で表しています）。

**例2:**

- 入力: `nums = [0,1,2,2,3,0,4,2], val = 2`
- 出力: `5, nums = [0,1,4,0,3,_,_,_]`
- 説明: 関数は `k = 5` を返し、`nums` の先頭5つの要素には `0`, `0`, `1`, `3`, `4` が入っている必要があります。この5つはどの順番でもかまいません。返した `k` 個より後ろに何が残っていてもかまいません（そのため `_` で表しています）。

**制約:**

- `0 <= nums.length <= 100`
- `0 <= nums[i] <= 50`
- `0 <= val <= 100`

## English (original)

Given an integer array `nums` and an integer `val`, remove all occurrences of `val` in `nums` **in-place**. The order of the elements may be changed. Then return *the number of elements in* `nums`* which are not equal to* `val`.

Consider the number of elements in `nums` which are not equal to `val` be `k`, to get accepted, you need to do the following things:

- Change the array `nums` such that the first `k` elements of `nums` contain the elements which are not equal to `val`. The remaining elements of `nums` are not important as well as the size of `nums`.
- Return `k`.

**Custom Judge:**

The judge will test your solution with the following code:

```
int[] nums = [...]; // Input array
int val = ...; // Value to remove
int[] expectedNums = [...]; // The expected answer with correct length.
                            // It is sorted with no values equaling val.

int k = removeElement(nums, val); // Calls your implementation

assert k == expectedNums.length;
sort(nums, 0, k); // Sort the first k elements of nums
for (int i = 0; i < actualLength; i++) {
    assert nums[i] == expectedNums[i];
}
```

If all assertions pass, then your solution will be **accepted**.

**Example 1:**

```
Input: nums = [3,2,2,3], val = 3
Output: 2, nums = [2,2,_,_]
Explanation: Your function should return k = 2, with the first two elements of nums being 2.
It does not matter what you leave beyond the returned k (hence they are underscores).
```

**Example 2:**

```
Input: nums = [0,1,2,2,3,0,4,2], val = 2
Output: 5, nums = [0,1,4,0,3,_,_,_]
Explanation: Your function should return k = 5, with the first five elements of nums containing 0, 0, 1, 3, and 4.
Note that the five elements can be returned in any order.
It does not matter what you leave beyond the returned k (hence they are underscores).
```

**Constraints:**

- `0 <= nums.length <= 100`
- `0 <= nums[i] <= 50`
- `0 <= val <= 100`
