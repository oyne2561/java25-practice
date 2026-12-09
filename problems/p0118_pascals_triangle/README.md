# 118. Pascal's Triangle

- 難易度: Easy
- トピック: Array, Dynamic Programming
- 元の問題: [https://leetcode.com/problems/pascals-triangle/](https://leetcode.com/problems/pascals-triangle/)
- 自分の解答を実行: `./run.sh 118`（`Solution.java`）
- 解答を実行: `./run.sh 118 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

整数 `numRows` が与えられます。

**パスカルの三角形** の最初の `numRows` 行を返してください。

**パスカルの三角形** では、各数はそのすぐ上にある2つの数の和になっていて、各行の最初と最後の数は 1 です。下の図のようになります:

![image](https://upload.wikimedia.org/wikipedia/commons/0/0d/PascalTriangleAnimated2.gif)

**例1:**

- 入力: `numRows = 5`
- 出力: `[[1],[1,1],[1,2,1],[1,3,3,1],[1,4,6,4,1]]`

**例2:**

- 入力: `numRows = 1`
- 出力: `[[1]]`

**制約:**

- `1 <= numRows <= 30`

## English (original)

You are given an integer `numRows`.

Return the first `numRows` of **Pascal's triangle**.

In **Pascal's triangle**, each number is the sum of the two numbers directly above it and the first and last number on each row must be equal to 1, as shown below:

![image](https://upload.wikimedia.org/wikipedia/commons/0/0d/PascalTriangleAnimated2.gif)

**Example 1:**

```
Input: numRows = 5
Output: [[1],[1,1],[1,2,1],[1,3,3,1],[1,4,6,4,1]]
```
**Example 2:**

```
Input: numRows = 1
Output: [[1]]
```

**Constraints:**

- `1 <= numRows <= 30`
