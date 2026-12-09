# 101. Symmetric Tree

- 難易度: Easy
- トピック: Tree, Depth-First Search, Breadth-First Search, Binary Tree
- 元の問題: [https://leetcode.com/problems/symmetric-tree/](https://leetcode.com/problems/symmetric-tree/)
- 自分の解答を実行: `./run.sh 101`（`Solution.java`）
- 解答を実行: `./run.sh 101 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

二分木の根 `root` が与えられます。この木が **自分自身の鏡像になっているか**（つまり、中心を通る縦の線に対して左右対称か）を判定してください。

**例1:**

![image](https://assets.leetcode.com/uploads/2021/02/19/symtree1.jpg)

- 入力: `root = [1,2,2,3,4,4,3]`
- 出力: `true`

**例2:**

![image](https://assets.leetcode.com/uploads/2021/02/19/symtree2.jpg)

- 入力: `root = [1,2,2,null,3,null,3]`
- 出力: `false`

**制約:**

- 木のノード数は `[1, 1000]` の範囲。
- `-100 <= Node.val <= 100`

**発展（Follow-up）:** 再帰と反復（ループ）の両方で解けますか？

## English (original)

Given the `root` of a binary tree, *check whether it is a mirror of itself* (i.e., symmetric around its center).

**Example 1:**

![image](https://assets.leetcode.com/uploads/2021/02/19/symtree1.jpg)

```
Input: root = [1,2,2,3,4,4,3]
Output: true
```

**Example 2:**

![image](https://assets.leetcode.com/uploads/2021/02/19/symtree2.jpg)

```
Input: root = [1,2,2,null,3,null,3]
Output: false
```

**Constraints:**

- The number of nodes in the tree is in the range `[1, 1000]`.
- `-100 <= Node.val <= 100`

**Follow up:** Could you solve it both recursively and iteratively?
