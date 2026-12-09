# 112. Path Sum

- 難易度: Easy
- トピック: Tree, Depth-First Search, Breadth-First Search, Binary Tree
- 元の問題: [https://leetcode.com/problems/path-sum/](https://leetcode.com/problems/path-sum/)
- 自分の解答を実行: `./run.sh 112`（`Solution.java`）
- 解答を実行: `./run.sh 112 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

二分木の根 `root` と整数 `targetSum` が与えられます。**根から葉までの道**（root-to-leaf path: 根から出発して葉で終わる、下向きの道）のうち、道の上の値をすべて足すと `targetSum` になるものがあれば `true` を返してください。

**葉（leaf）** とは、子を1つも持たないノードのことです。

**例1:**

![image](https://assets.leetcode.com/uploads/2021/01/18/pathsum1.jpg)

- 入力: `root = [5,4,8,11,null,13,4,7,2,null,null,null,1], targetSum = 22`
- 出力: `true`
- 説明: 合計が targetSum になる根から葉までの道は、図に示したとおりです。

**例2:**

![image](https://assets.leetcode.com/uploads/2021/01/18/pathsum2.jpg)

- 入力: `root = [1,2,3], targetSum = 5`
- 出力: `false`
- 説明: この木には根から葉までの道が2本あります。
  - (1 --> 2): 合計は 3
  - (1 --> 3): 合計は 4

  合計が 5 になる根から葉までの道はありません。

**例3:**

- 入力: `root = [], targetSum = 0`
- 出力: `false`
- 説明: 木が空なので、根から葉までの道は1本もありません。

**制約:**

- 木のノード数は `[0, 5000]` の範囲。
- `-1000 <= Node.val <= 1000`
- `-1000 <= targetSum <= 1000`

## English (original)

Given the `root` of a binary tree and an integer `targetSum`, return `true` if the tree has a **root-to-leaf** path such that adding up all the values along the path equals `targetSum`.

A **leaf** is a node with no children.

**Example 1:**

![image](https://assets.leetcode.com/uploads/2021/01/18/pathsum1.jpg)

```
Input: root = [5,4,8,11,null,13,4,7,2,null,null,null,1], targetSum = 22
Output: true
Explanation: The root-to-leaf path with the target sum is shown.
```

**Example 2:**

![image](https://assets.leetcode.com/uploads/2021/01/18/pathsum2.jpg)

```
Input: root = [1,2,3], targetSum = 5
Output: false
Explanation: There are two root-to-leaf paths in the tree:
(1 --> 2): The sum is 3.
(1 --> 3): The sum is 4.
There is no root-to-leaf path with sum = 5.
```

**Example 3:**

```
Input: root = [], targetSum = 0
Output: false
Explanation: Since the tree is empty, there are no root-to-leaf paths.
```

**Constraints:**

- The number of nodes in the tree is in the range `[0, 5000]`.
- `-1000 <= Node.val <= 1000`
- `-1000 <= targetSum <= 1000`
