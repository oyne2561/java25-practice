# 104. Maximum Depth of Binary Tree

- 難易度: Easy
- トピック: Tree, Depth-First Search, Breadth-First Search, Binary Tree
- 元の問題: [https://leetcode.com/problems/maximum-depth-of-binary-tree/](https://leetcode.com/problems/maximum-depth-of-binary-tree/)
- 自分の解答を実行: `./run.sh 104`（`Solution.java`）
- 解答を実行: `./run.sh 104 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

二分木の根 `root` が与えられます。この木の **最大の深さ** を返してください。

二分木の **最大の深さ** とは、根から一番遠い葉（leaf: 子を持たないノード）まで下りる最長の道のりに含まれる **ノードの数** のことです。

**例1:**

![image](https://assets.leetcode.com/uploads/2020/11/26/tmp-tree.jpg)

- 入力: `root = [3,9,20,null,null,15,7]`
- 出力: `3`

**例2:**

- 入力: `root = [1,null,2]`
- 出力: `2`

**制約:**

- 木のノード数は `[0, 10^4]` の範囲。
- `-100 <= Node.val <= 100`

## English (original)

Given the `root` of a binary tree, return *its maximum depth*.

A binary tree's **maximum depth** is the number of nodes along the longest path from the root node down to the farthest leaf node.

**Example 1:**

![image](https://assets.leetcode.com/uploads/2020/11/26/tmp-tree.jpg)

```
Input: root = [3,9,20,null,null,15,7]
Output: 3
```

**Example 2:**

```
Input: root = [1,null,2]
Output: 2
```

**Constraints:**

- The number of nodes in the tree is in the range `[0, 10^4]`.
- `-100 <= Node.val <= 100`
