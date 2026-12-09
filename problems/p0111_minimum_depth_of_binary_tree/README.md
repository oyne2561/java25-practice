# 111. Minimum Depth of Binary Tree

- 難易度: Easy
- トピック: Tree, Depth-First Search, Breadth-First Search, Binary Tree
- 元の問題: [https://leetcode.com/problems/minimum-depth-of-binary-tree/](https://leetcode.com/problems/minimum-depth-of-binary-tree/)
- 自分の解答を実行: `./run.sh 111`（`Solution.java`）
- 解答を実行: `./run.sh 111 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

二分木が与えられます。この木の **最小の深さ** を求めてください。

最小の深さとは、根から **一番近い葉** まで下りる最短の道のりに含まれる **ノードの数** のことです。

**注:** 葉（leaf）とは、子を1つも持たないノードのことです。

**例1:**

![image](https://assets.leetcode.com/uploads/2020/10/12/ex_depth.jpg)

- 入力: `root = [3,9,20,null,null,15,7]`
- 出力: `2`

**例2:**

- 入力: `root = [2,null,3,null,4,null,5,null,6]`
- 出力: `5`

**制約:**

- 木のノード数は `[0, 10^5]` の範囲。
- `-1000 <= Node.val <= 1000`

## English (original)

Given a binary tree, find its minimum depth.

The minimum depth is the number of nodes along the shortest path from the root node down to the nearest leaf node.

**Note:** A leaf is a node with no children.

**Example 1:**

![image](https://assets.leetcode.com/uploads/2020/10/12/ex_depth.jpg)

```
Input: root = [3,9,20,null,null,15,7]
Output: 2
```

**Example 2:**

```
Input: root = [2,null,3,null,4,null,5,null,6]
Output: 5
```

**Constraints:**

- The number of nodes in the tree is in the range `[0, 10^5]`.
- `-1000 <= Node.val <= 1000`
