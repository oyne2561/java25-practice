# 21. Merge Two Sorted Lists

- 難易度: Easy
- トピック: Linked List, Recursion
- 元の問題: [https://leetcode.com/problems/merge-two-sorted-lists/](https://leetcode.com/problems/merge-two-sorted-lists/)
- 自分の解答を実行: `./run.sh 21`（`Solution.java`）
- 解答を実行: `./run.sh 21 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

ソート済みの連結リスト `list1` と `list2` の先頭ノード（head）が与えられます。

この2つのリストを、**ソートされた** 1つのリストにまとめてください（マージ）。まとめたリストは元のノードをすべて含み、値が非減少順（小さい順。同じ値が続いてもよい）に並ぶように、ノード同士のつなぎ方（`next` の向き先）を組み替えて作ります。

*まとめた連結リストの先頭ノード* を返してください。

**例1:**

![image](https://assets.leetcode.com/uploads/2020/10/03/merge_ex1.jpg)

- 入力: `list1 = [1,2,4], list2 = [1,3,4]`
- 出力: `[1,1,2,3,4,4]`

**例2:**

- 入力: `list1 = [], list2 = []`
- 出力: `[]`

**例3:**

- 入力: `list1 = [], list2 = [0]`
- 出力: `[0]`

**制約:**

- 両方のリストのノード数は `[0, 50]` の範囲。
- `-100 <= Node.val <= 100`
- `list1` と `list2` はどちらも **非減少順**（小さい順）にソートされている。

## English (original)

You are given the heads of two sorted linked lists `list1` and `list2`.

Merge the two lists into one **sorted** list. The merged list must contain all the original nodes, with their links rearranged so that the values are in non-decreasing order.

Return *the head of the merged linked list*.

**Example 1:**

![image](https://assets.leetcode.com/uploads/2020/10/03/merge_ex1.jpg)

```
Input: list1 = [1,2,4], list2 = [1,3,4]
Output: [1,1,2,3,4,4]
```

**Example 2:**

```
Input: list1 = [], list2 = []
Output: []
```

**Example 3:**

```
Input: list1 = [], list2 = [0]
Output: [0]
```

**Constraints:**

- The number of nodes in both lists is in the range `[0, 50]`.
- `-100 <= Node.val <= 100`
- Both `list1` and `list2` are sorted in **non-decreasing** order.
