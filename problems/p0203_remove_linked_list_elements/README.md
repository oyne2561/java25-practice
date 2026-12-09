# 203. Remove Linked List Elements

- 難易度: Easy
- トピック: Linked List, Recursion
- 元の問題: [https://leetcode.com/problems/remove-linked-list-elements/](https://leetcode.com/problems/remove-linked-list-elements/)
- 自分の解答を実行: `./run.sh 203`（`Solution.java`）
- 解答を実行: `./run.sh 203 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

連結リストの先頭ノード `head` と整数 `val` が与えられます。`Node.val == val` であるノードをリストからすべて削除し、*新しい先頭ノード* を返してください。

**例1:**

![image](https://assets.leetcode.com/uploads/2021/03/06/removelinked-list.jpg)

- 入力: `head = [1,2,6,3,4,5,6], val = 6`
- 出力: `[1,2,3,4,5]`

**例2:**

- 入力: `head = [], val = 1`
- 出力: `[]`

**例3:**

- 入力: `head = [7,7,7,7], val = 7`
- 出力: `[]`

**制約:**

- リストのノード数は `[0, 10^4]` の範囲。
- `1 <= Node.val <= 50`
- `0 <= val <= 50`

## English (original)

Given the `head` of a linked list and an integer `val`, remove all the nodes of the linked list that has `Node.val == val`, and return *the new head*.

**Example 1:**

![image](https://assets.leetcode.com/uploads/2021/03/06/removelinked-list.jpg)

```
Input: head = [1,2,6,3,4,5,6], val = 6
Output: [1,2,3,4,5]
```

**Example 2:**

```
Input: head = [], val = 1
Output: []
```

**Example 3:**

```
Input: head = [7,7,7,7], val = 7
Output: []
```

**Constraints:**

- The number of nodes in the list is in the range `[0, 10^4]`.
- `1 <= Node.val <= 50`
- `0 <= val <= 50`
