# 94. Binary Tree Inorder Traversal

- 難易度: Easy
- トピック: Stack, Tree, Depth-First Search, Binary Tree
- 元の問題: [https://leetcode.com/problems/binary-tree-inorder-traversal/](https://leetcode.com/problems/binary-tree-inorder-traversal/)
- 自分の解答を実行: `./run.sh 94`（`Solution.java`）
- 解答を実行: `./run.sh 94 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

二分木の根 `root` が与えられます。この木のノードの値を **中間順（inorder: 左の部分木 → 自分 → 右の部分木 の順）** でたどったときの並びを返してください。

**例1:**

- 入力: `root = [1,null,2,3]`
- 出力: `[1,3,2]`
- 説明:

![image](https://assets.leetcode.com/uploads/2024/08/29/screenshot-2024-08-29-202743.png)

**例2:**

- 入力: `root = [1,2,3,4,5,null,8,null,null,6,7,9]`
- 出力: `[4,2,6,5,7,1,3,9,8]`
- 説明:

![image](https://assets.leetcode.com/uploads/2024/08/29/tree_2.png)

**例3:**

- 入力: `root = []`
- 出力: `[]`

**例4:**

- 入力: `root = [1]`
- 出力: `[1]`

**制約:**

- 木のノード数は `[0, 100]` の範囲。
- `-100 <= Node.val <= 100`

**発展（Follow-up）:** 再帰で解くのは簡単です。反復（ループとスタック）で解けますか？

## English (original)

Given the `root` of a binary tree, return *the inorder traversal of its nodes' values*.

**Example 1:**

**Input:** root = [1,null,2,3]

**Output:** [1,3,2]

**Explanation:**

![image](https://assets.leetcode.com/uploads/2024/08/29/screenshot-2024-08-29-202743.png)

**Example 2:**

**Input:** root = [1,2,3,4,5,null,8,null,null,6,7,9]

**Output:** [4,2,6,5,7,1,3,9,8]

**Explanation:**

![image](https://assets.leetcode.com/uploads/2024/08/29/tree_2.png)

**Example 3:**

**Input:** root = []

**Output:** []

**Example 4:**

**Input:** root = [1]

**Output:** [1]

**Constraints:**

- The number of nodes in the tree is in the range `[0, 100]`.
- `-100 <= Node.val <= 100`

**Follow up:** Recursive solution is trivial, could you do it iteratively?
