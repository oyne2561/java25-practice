# 234. Palindrome Linked List

- 難易度: Easy
- トピック: Linked List, Two Pointers, Stack, Recursion
- 元の問題: [https://leetcode.com/problems/palindrome-linked-list/](https://leetcode.com/problems/palindrome-linked-list/)
- 自分の解答を実行: `./run.sh 234`（`Solution.java`）
- 解答を実行: `./run.sh 234 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

単方向連結リストの先頭ノード `head` が与えられます。そのリストが **回文**（前から読んでも後ろから読んでも同じ並び）なら `true`、そうでなければ `false` を返してください。

**例1:**

![image](https://assets.leetcode.com/uploads/2021/03/03/pal1linked-list.jpg)

- 入力: `head = [1,2,2,1]`
- 出力: `true`

**例2:**

![image](https://assets.leetcode.com/uploads/2021/03/03/pal2linked-list.jpg)

- 入力: `head = [1,2]`
- 出力: `false`

**制約:**

- リストのノード数は `[1, 10^5]` の範囲。
- `0 <= Node.val <= 9`

**発展（Follow-up）:** 時間 `O(n)`、空間 `O(1)` で解けますか？

## English (original)

Given the `head` of a singly linked list, return `true`* if it is a* *palindrome** or* `false`* otherwise*.

**Example 1:**

![image](https://assets.leetcode.com/uploads/2021/03/03/pal1linked-list.jpg)

```
Input: head = [1,2,2,1]
Output: true
```

**Example 2:**

![image](https://assets.leetcode.com/uploads/2021/03/03/pal2linked-list.jpg)

```
Input: head = [1,2]
Output: false
```

**Constraints:**

- The number of nodes in the list is in the range `[1, 10^5]`.
- `0 <= Node.val <= 9`

**Follow up:** Could you do it in `O(n)` time and `O(1)` space?
