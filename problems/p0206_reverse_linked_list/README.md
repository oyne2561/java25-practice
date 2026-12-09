# 206. Reverse Linked List

- 難易度: Easy
- トピック: Linked List, Recursion
- 元の問題: [https://leetcode.com/problems/reverse-linked-list/](https://leetcode.com/problems/reverse-linked-list/)
- 自分の解答を実行: `./run.sh 206`（`Solution.java`）
- 解答を実行: `./run.sh 206 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

単方向連結リストの先頭ノード `head` が与えられます。リストを逆順にして、*逆順にしたリスト* を返してください。

**例1:**

![image](https://assets.leetcode.com/uploads/2021/02/19/rev1ex1.jpg)

- 入力: `head = [1,2,3,4,5]`
- 出力: `[5,4,3,2,1]`

**例2:**

![image](https://assets.leetcode.com/uploads/2021/02/19/rev1ex2.jpg)

- 入力: `head = [1,2]`
- 出力: `[2,1]`

**例3:**

- 入力: `head = []`
- 出力: `[]`

**制約:**

- リストのノード数は `[0, 5000]` の範囲。
- `-5000 <= Node.val <= 5000`

**発展（Follow-up）:** 連結リストは反復（ループ）でも再帰でも逆順にできます。両方とも実装できますか？

## English (original)

Given the `head` of a singly linked list, reverse the list, and return *the reversed list*.

**Example 1:**

![image](https://assets.leetcode.com/uploads/2021/02/19/rev1ex1.jpg)

```
Input: head = [1,2,3,4,5]
Output: [5,4,3,2,1]
```

**Example 2:**

![image](https://assets.leetcode.com/uploads/2021/02/19/rev1ex2.jpg)

```
Input: head = [1,2]
Output: [2,1]
```

**Example 3:**

```
Input: head = []
Output: []
```

**Constraints:**

- The number of nodes in the list is the range `[0, 5000]`.
- `-5000 <= Node.val <= 5000`

**Follow up:** A linked list can be reversed either iteratively or recursively. Could you implement both?
