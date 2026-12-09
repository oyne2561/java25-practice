# 110. Balanced Binary Tree

- 難易度: Easy
- トピック: Tree, Depth-First Search, Binary Tree
- 元の問題: [https://leetcode.com/problems/balanced-binary-tree/](https://leetcode.com/problems/balanced-binary-tree/)
- 自分の解答を実行: `./run.sh 110`（`Solution.java`）
- 解答を実行: `./run.sh 110 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

二分木が与えられます。この木が **高さバランスが取れているか**（height-balanced: どのノードでも、左の部分木と右の部分木の高さの差が 1 以下であること）を判定してください。

**例1:**

![image](https://assets.leetcode.com/uploads/2020/10/06/balance_1.jpg)

- 入力: `root = [3,9,20,null,null,15,7]`
- 出力: `true`

**例2:**

![image](https://assets.leetcode.com/uploads/2020/10/06/balance_2.jpg)

- 入力: `root = [1,2,2,3,3,null,null,4,4]`
- 出力: `false`

**例3:**

- 入力: `root = []`
- 出力: `true`

**制約:**

- 木のノード数は `[0, 5000]` の範囲。
- `-10^4 <= Node.val <= 10^4`

## English (original)

Given a binary tree, determine if it is **height-balanced**.

**Example 1:**

![image](https://assets.leetcode.com/uploads/2020/10/06/balance_1.jpg)

```
Input: root = [3,9,20,null,null,15,7]
Output: true
```

**Example 2:**

![image](https://assets.leetcode.com/uploads/2020/10/06/balance_2.jpg)

```
Input: root = [1,2,2,3,3,null,null,4,4]
Output: false
```

**Example 3:**

```
Input: root = []
Output: true
```

**Constraints:**

- The number of nodes in the tree is in the range `[0, 5000]`.
- `-10^4 <= Node.val <= 10^4`
