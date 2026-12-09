# 108. Convert Sorted Array to Binary Search Tree

- 難易度: Easy
- トピック: Array, Divide and Conquer, Tree, Binary Search Tree, Binary Tree
- 元の問題: [https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/](https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/)
- 自分の解答を実行: `./run.sh 108`（`Solution.java`）
- 解答を実行: `./run.sh 108 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

要素が **昇順（小さい順）** に並んだ整数配列 `nums` が与えられます。これを **高さバランスの取れた（height-balanced: どのノードでも左右の部分木の高さの差が 1 以下）** 二分探索木（BST: どのノードでも「左の部分木の値 < 自分 < 右の部分木の値」となる二分木）に変換してください。

**例1:**

![image](https://assets.leetcode.com/uploads/2021/02/18/btree1.jpg)

- 入力: `nums = [-10,-3,0,5,9]`
- 出力: `[0,-3,9,-10,null,5]`
- 説明: `[0,-10,5,null,-3,null,9]` も正解として認められます。

![image](https://assets.leetcode.com/uploads/2021/02/18/btree2.jpg)

**例2:**

![image](https://assets.leetcode.com/uploads/2021/02/18/btree.jpg)

- 入力: `nums = [1,3]`
- 出力: `[3,1]`
- 説明: `[1,null,3]` と `[3,1]` はどちらも高さバランスの取れた BST です。

**制約:**

- `1 <= nums.length <= 10^4`
- `-10^4 <= nums[i] <= 10^4`
- `nums` は **狭義の昇順**（同じ値がなく、厳密に増えていく順）に並んでいる。

## English (original)

Given an integer array `nums` where the elements are sorted in **ascending order**, convert *it to a* ***height-balanced*** *binary search tree*.

**Example 1:**

![image](https://assets.leetcode.com/uploads/2021/02/18/btree1.jpg)

```
Input: nums = [-10,-3,0,5,9]
Output: [0,-3,9,-10,null,5]
Explanation: [0,-10,5,null,-3,null,9] is also accepted:
```

![image](https://assets.leetcode.com/uploads/2021/02/18/btree2.jpg)

**Example 2:**

![image](https://assets.leetcode.com/uploads/2021/02/18/btree.jpg)

```
Input: nums = [1,3]
Output: [3,1]
Explanation: [1,null,3] and [3,1] are both height-balanced BSTs.
```

**Constraints:**

- `1 <= nums.length <= 10^4`
- `-10^4 <= nums[i] <= 10^4`
- `nums` is sorted in a **strictly increasing** order.
