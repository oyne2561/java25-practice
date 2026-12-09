# 83. Remove Duplicates from Sorted List

- 難易度: Easy
- トピック: Linked List
- 元の問題: [https://leetcode.com/problems/remove-duplicates-from-sorted-list/](https://leetcode.com/problems/remove-duplicates-from-sorted-list/)
- 自分の解答を実行: `./run.sh 83`（`Solution.java`）
- 解答を実行: `./run.sh 83 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

ソート済みの連結リストの先頭ノード `head` が与えられます。*各値がちょうど1回だけ現れるように、重複しているノードを削除してください*。*結果のリストも **ソートされた状態** で返してください*。

**例1:**

![image](https://assets.leetcode.com/uploads/2021/01/04/list1.jpg)

- 入力: `head = [1,1,2]`
- 出力: `[1,2]`

**例2:**

![image](https://assets.leetcode.com/uploads/2021/01/04/list2.jpg)

- 入力: `head = [1,1,2,3,3]`
- 出力: `[1,2,3]`

**制約:**

- リストのノード数は `[0, 300]` の範囲。
- `-100 <= Node.val <= 100`
- リストは昇順に **ソートされている** ことが保証されている。

## English (original)

Given the `head` of a sorted linked list, *delete all duplicates such that each element appears only once*. Return *the linked list **sorted** as well*.

**Example 1:**

![image](https://assets.leetcode.com/uploads/2021/01/04/list1.jpg)

```
Input: head = [1,1,2]
Output: [1,2]
```

**Example 2:**

![image](https://assets.leetcode.com/uploads/2021/01/04/list2.jpg)

```
Input: head = [1,1,2,3,3]
Output: [1,2,3]
```

**Constraints:**

- The number of nodes in the list is in the range `[0, 300]`.
- `-100 <= Node.val <= 100`
- The list is guaranteed to be **sorted** in ascending order.
