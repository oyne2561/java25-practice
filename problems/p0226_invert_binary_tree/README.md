# 226. Invert Binary Tree

- 難易度: Easy
- トピック: Tree, Depth-First Search, Breadth-First Search, Binary Tree
- 元の問題: [https://leetcode.com/problems/invert-binary-tree/](https://leetcode.com/problems/invert-binary-tree/)
- 自分の解答を実行: `./run.sh 226`（`Solution.java`）
- 解答を実行: `./run.sh 226 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

二分木の根 `root` が与えられます。この木を **左右反転**（すべてのノードで左の子と右の子を入れ替える）し、その **根** を返してください。

**例1:**

![image](https://assets.leetcode.com/uploads/2021/03/14/invert1-tree.jpg)

- 入力: `root = [4,2,7,1,3,6,9]`
- 出力: `[4,7,2,9,6,3,1]`

**例2:**

![image](https://assets.leetcode.com/uploads/2021/03/14/invert2-tree.jpg)

- 入力: `root = [2,1,3]`
- 出力: `[2,3,1]`

**例3:**

- 入力: `root = []`
- 出力: `[]`

**制約:**

- 木のノード数は `[0, 100]` の範囲。
- `-100 <= Node.val <= 100`

## English (original)

Given the `root` of a binary tree, invert the tree, and return *its root*.

**Example 1:**

![image](https://assets.leetcode.com/uploads/2021/03/14/invert1-tree.jpg)

```
Input: root = [4,2,7,1,3,6,9]
Output: [4,7,2,9,6,3,1]
```

**Example 2:**

![image](https://assets.leetcode.com/uploads/2021/03/14/invert2-tree.jpg)

```
Input: root = [2,1,3]
Output: [2,3,1]
```

**Example 3:**

```
Input: root = []
Output: []
```

**Constraints:**

- The number of nodes in the tree is in the range `[0, 100]`.
- `-100 <= Node.val <= 100`
