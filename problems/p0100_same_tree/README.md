# 100. Same Tree

- 難易度: Easy
- トピック: Tree, Depth-First Search, Breadth-First Search, Binary Tree
- 元の問題: [https://leetcode.com/problems/same-tree/](https://leetcode.com/problems/same-tree/)
- 自分の解答を実行: `./run.sh 100`（`Solution.java`）
- 解答を実行: `./run.sh 100 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

2つの二分木の根 `p` と `q` が与えられます。2つの木が同じかどうかを判定する関数を書いてください。

2つの二分木は、**形（構造）がまったく同じ** で、なおかつ **対応する位置のノードの値も同じ** とき「同じ」とみなします。

**例1:**

![image](https://assets.leetcode.com/uploads/2020/12/20/ex1.jpg)

- 入力: `p = [1,2,3], q = [1,2,3]`
- 出力: `true`

**例2:**

![image](https://assets.leetcode.com/uploads/2020/12/20/ex2.jpg)

- 入力: `p = [1,2], q = [1,null,2]`
- 出力: `false`

**例3:**

![image](https://assets.leetcode.com/uploads/2020/12/20/ex3.jpg)

- 入力: `p = [1,2,1], q = [1,1,2]`
- 出力: `false`

**制約:**

- どちらの木もノード数は `[0, 100]` の範囲。
- `-10^4 <= Node.val <= 10^4`

## English (original)

Given the roots of two binary trees `p` and `q`, write a function to check if they are the same or not.

Two binary trees are considered the same if they are structurally identical, and the nodes have the same value.

**Example 1:**

![image](https://assets.leetcode.com/uploads/2020/12/20/ex1.jpg)

```
Input: p = [1,2,3], q = [1,2,3]
Output: true
```

**Example 2:**

![image](https://assets.leetcode.com/uploads/2020/12/20/ex2.jpg)

```
Input: p = [1,2], q = [1,null,2]
Output: false
```

**Example 3:**

![image](https://assets.leetcode.com/uploads/2020/12/20/ex3.jpg)

```
Input: p = [1,2,1], q = [1,1,2]
Output: false
```

**Constraints:**

- The number of nodes in both trees is in the range `[0, 100]`.
- `-10^4 <= Node.val <= 10^4`
