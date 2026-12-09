# 141. Linked List Cycle

- 難易度: Easy
- トピック: Hash Table, Linked List, Two Pointers, Floyd's Cycle Finding Algorithm
- 元の問題: [https://leetcode.com/problems/linked-list-cycle/](https://leetcode.com/problems/linked-list-cycle/)
- 自分の解答を実行: `./run.sh 141`（`Solution.java`）
- 解答を実行: `./run.sh 141 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

連結リストの先頭ノード `head` が与えられます。この連結リストに循環（サイクル）があるかどうかを判定してください。

`next` ポインタをたどり続けたときに、一度通ったノードにもう一度たどり着けるなら、そのリストには循環があります。内部的には、末尾ノードの `next` がつながっている先のノードの添字（0始まり）を `pos` で表しています。**`pos` は引数として渡されない点に注意してください**（テストデータを作るためだけに使われます）。

循環があれば `true` を、なければ `false` を返してください。

**例1:**

![image](https://assets.leetcode.com/uploads/2018/12/07/circularlinkedlist.png)

- 入力: `head = [3,2,0,-4], pos = 1`
- 出力: `true`
- 説明: 末尾が添字1（0始まり）のノードにつながっているので、循環があります。

**例2:**

![image](https://assets.leetcode.com/uploads/2018/12/07/circularlinkedlist_test2.png)

- 入力: `head = [1,2], pos = 0`
- 出力: `true`
- 説明: 末尾が添字0のノードにつながっているので、循環があります。

**例3:**

![image](https://assets.leetcode.com/uploads/2018/12/07/circularlinkedlist_test3.png)

- 入力: `head = [1], pos = -1`
- 出力: `false`
- 説明: 循環はありません。

**制約:**

- リストのノード数は `[0, 10^4]` の範囲。
- `-10^5 <= Node.val <= 10^5`
- `pos` は `-1`、またはリスト内の **有効な添字**。

**発展（Follow-up）:** `O(1)`（つまり一定量）のメモリで解けますか？

## English (original)

Given `head`, the head of a linked list, determine if the linked list has a cycle in it.

There is a cycle in a linked list if there is some node in the list that can be reached again by continuously following the `next` pointer. Internally, `pos` is used to denote the index of the node that tail's `next` pointer is connected to. **Note that `pos` is not passed as a parameter**.

Return `true`* if there is a cycle in the linked list*. Otherwise, return `false`.

**Example 1:**

![image](https://assets.leetcode.com/uploads/2018/12/07/circularlinkedlist.png)

```
Input: head = [3,2,0,-4], pos = 1
Output: true
Explanation: There is a cycle in the linked list, where the tail connects to the 1st node (0-indexed).
```

**Example 2:**

![image](https://assets.leetcode.com/uploads/2018/12/07/circularlinkedlist_test2.png)

```
Input: head = [1,2], pos = 0
Output: true
Explanation: There is a cycle in the linked list, where the tail connects to the 0th node.
```

**Example 3:**

![image](https://assets.leetcode.com/uploads/2018/12/07/circularlinkedlist_test3.png)

```
Input: head = [1], pos = -1
Output: false
Explanation: There is no cycle in the linked list.
```

**Constraints:**

- The number of the nodes in the list is in the range `[0, 10^4]`.
- `-10^5 <= Node.val <= 10^5`
- `pos` is `-1` or a **valid index** in the linked-list.

**Follow up:** Can you solve it using `O(1)` (i.e. constant) memory?
