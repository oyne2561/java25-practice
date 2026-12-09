# 543. Diameter of Binary Tree

- 難易度: Easy
- トピック: Tree, Depth-First Search, Binary Tree, DP on Trees
- 元の問題: [https://leetcode.com/problems/diameter-of-binary-tree/](https://leetcode.com/problems/diameter-of-binary-tree/)
- 自分の解答を実行: `./run.sh 543`（`Solution.java`）
- 解答を実行: `./run.sh 543 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

二分木の根 `root` が与えられます。この木の **直径** の **長さ** を返してください。

二分木の **直径** とは、木の中の任意の2つのノードを結ぶ道のうち、**最も長いものの長さ** です。この道は根 `root` を通ることも、通らないこともあります。

2つのノードを結ぶ道の **長さ** は、その間にある **辺（ノードどうしをつなぐ線）の数** で表します。

**例1:**

![image](https://assets.leetcode.com/uploads/2021/03/06/diamtree.jpg)

- 入力: `root = [1,2,3,4,5]`
- 出力: `3`
- 説明: 3 は、道 `[4,2,1,3]` または `[5,2,1,3]` の長さです。

**例2:**

- 入力: `root = [1,2]`
- 出力: `1`

**制約:**

- 木のノード数は `[1, 10^4]` の範囲。
- `-100 <= Node.val <= 100`

## English (original)

Given the `root` of a binary tree, return *the length of the **diameter** of the tree*.

The **diameter** of a binary tree is the **length** of the longest path between any two nodes in a tree. This path may or may not pass through the `root`.

The **length** of a path between two nodes is represented by the number of edges between them.

**Example 1:**

![image](https://assets.leetcode.com/uploads/2021/03/06/diamtree.jpg)

```
Input: root = [1,2,3,4,5]
Output: 3
Explanation: 3 is the length of the path [4,2,1,3] or [5,2,1,3].
```

**Example 2:**

```
Input: root = [1,2]
Output: 1
```

**Constraints:**

- The number of nodes in the tree is in the range `[1, 10^4]`.
- `-100 <= Node.val <= 100`
