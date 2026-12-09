# 160. Intersection of Two Linked Lists

- 難易度: Easy
- トピック: Hash Table, Linked List, Two Pointers
- 元の問題: [https://leetcode.com/problems/intersection-of-two-linked-lists/](https://leetcode.com/problems/intersection-of-two-linked-lists/)
- 自分の解答を実行: `./run.sh 160`（`Solution.java`）
- 解答を実行: `./run.sh 160 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

2つの単方向連結リストの先頭ノード `headA` と `headB` が与えられます。*2つのリストが交差する（合流する）ノード* を返してください。2つのリストがまったく交差しない場合は `null` を返してください。

たとえば、次の2つの連結リストはノード `c1` から交差しています（`c1` 以降は2つのリストで同じノードを共有しています）。

![image](https://assets.leetcode.com/uploads/2021/03/05/160_statement.png)

テストケースは、連結構造全体のどこにも循環がないように作られています。

**注意:** 関数が終わったあと、連結リストは **元の構造のまま** でなければなりません（`next` を書き換えたままにしてはいけません）。

**カスタムジャッジ（採点方法）について:**

**ジャッジ（採点プログラム）** には次の入力が与えられます（あなたのプログラムにはこれらは **渡されません**）。

- `intersectVal` - 交差するノードの値。交差するノードがなければ `0`。
- `listA` - 1つ目の連結リスト。
- `listB` - 2つ目の連結リスト。
- `skipA` - `listA` の先頭から交差ノードにたどり着くまでに飛ばすノード数。
- `skipB` - `listB` の先頭から交差ノードにたどり着くまでに飛ばすノード数。

ジャッジはこれらの入力から連結構造を組み立て、2つの先頭ノード `headA` と `headB` をあなたのプログラムに渡します。交差ノードを正しく返せれば **正解（Accepted）** になります。

**例1:**

![image](https://assets.leetcode.com/uploads/2021/03/05/160_example_1_1.png)

- 入力: `intersectVal = 8, listA = [4,1,8,4,5], listB = [5,6,1,8,4,5], skipA = 2, skipB = 3`
- 出力: `Intersected at '8'`（値 8 のノードで交差）
- 説明: 交差ノードの値は 8 です（2つのリストが交差する場合、この値は 0 にはなりません）。A の先頭から読むと `[4,1,8,4,5]`、B の先頭から読むと `[5,6,1,8,4,5]` です。A では交差ノードの前に 2 個、B では 3 個のノードがあります。
  - 交差ノードの値が 1 ではないことに注意してください。A と B にある値 1 のノード（A の2番目と B の3番目）は、別々のノード（参照）です。つまり、メモリ上の別の場所を指しています。一方、A と B にある値 8 のノード（A の3番目と B の4番目）は、メモリ上の同じ場所を指しています。

**例2:**

![image](https://assets.leetcode.com/uploads/2021/03/05/160_example_2.png)

- 入力: `intersectVal = 2, listA = [1,9,1,2,4], listB = [3,2,4], skipA = 3, skipB = 1`
- 出力: `Intersected at '2'`（値 2 のノードで交差）
- 説明: 交差ノードの値は 2 です（2つのリストが交差する場合、この値は 0 にはなりません）。A の先頭から読むと `[1,9,1,2,4]`、B の先頭から読むと `[3,2,4]` です。A では交差ノードの前に 3 個、B では 1 個のノードがあります。

**例3:**

![image](https://assets.leetcode.com/uploads/2021/03/05/160_example_3.png)

- 入力: `intersectVal = 0, listA = [2,6,4], listB = [1,5], skipA = 3, skipB = 2`
- 出力: `No intersection`（交差なし）
- 説明: A の先頭から読むと `[2,6,4]`、B の先頭から読むと `[1,5]` です。2つのリストは交差しないので `intersectVal` は 0 で、`skipA` と `skipB` は任意の値です。
- 説明: 2つのリストは交差しないので、`null` を返します。

**制約:**

- `listA` のノード数は `m`。
- `listB` のノード数は `n`。
- `1 <= m, n <= 3 * 10^4`
- `1 <= Node.val <= 10^5`
- `0 <= skipA <= m`
- `0 <= skipB <= n`
- `listA` と `listB` が交差しない場合、`intersectVal` は `0`。
- `listA` と `listB` が交差する場合、`intersectVal == listA[skipA] == listB[skipB]`。

**発展（Follow-up）:** 時間 `O(m + n)`、メモリ `O(1)` だけで動く解法を書けますか？

## English (original)

Given the heads of two singly linked-lists `headA` and `headB`, return *the node at which the two lists intersect*. If the two linked lists have no intersection at all, return `null`.

For example, the following two linked lists begin to intersect at node `c1`:

![image](https://assets.leetcode.com/uploads/2021/03/05/160_statement.png)

The test cases are generated such that there are no cycles anywhere in the entire linked structure.

**Note** that the linked lists must **retain their original structure** after the function returns.

**Custom Judge:**

The inputs to the **judge** are given as follows (your program is **not** given these inputs):

- `intersectVal` - The value of the node where the intersection occurs. This is `0` if there is no intersected node.
- `listA` - The first linked list.
- `listB` - The second linked list.
- `skipA` - The number of nodes to skip ahead in `listA` (starting from the head) to get to the intersected node.
- `skipB` - The number of nodes to skip ahead in `listB` (starting from the head) to get to the intersected node.

The judge will then create the linked structure based on these inputs and pass the two heads, `headA` and `headB` to your program. If you correctly return the intersected node, then your solution will be **accepted**.

**Example 1:**

![image](https://assets.leetcode.com/uploads/2021/03/05/160_example_1_1.png)

```
Input: intersectVal = 8, listA = [4,1,8,4,5], listB = [5,6,1,8,4,5], skipA = 2, skipB = 3
Output: Intersected at '8'
Explanation: The intersected node's value is 8 (note that this must not be 0 if the two lists intersect).
From the head of A, it reads as [4,1,8,4,5]. From the head of B, it reads as [5,6,1,8,4,5]. There are 2 nodes before the intersected node in A; There are 3 nodes before the intersected node in B.
- Note that the intersected node's value is not 1 because the nodes with value 1 in A and B (2nd node in A and 3rd node in B) are different node references. In other words, they point to two different locations in memory, while the nodes with value 8 in A and B (3rd node in A and 4th node in B) point to the same location in memory.
```

**Example 2:**

![image](https://assets.leetcode.com/uploads/2021/03/05/160_example_2.png)

```
Input: intersectVal = 2, listA = [1,9,1,2,4], listB = [3,2,4], skipA = 3, skipB = 1
Output: Intersected at '2'
Explanation: The intersected node's value is 2 (note that this must not be 0 if the two lists intersect).
From the head of A, it reads as [1,9,1,2,4]. From the head of B, it reads as [3,2,4]. There are 3 nodes before the intersected node in A; There are 1 node before the intersected node in B.
```

**Example 3:**

![image](https://assets.leetcode.com/uploads/2021/03/05/160_example_3.png)

```
Input: intersectVal = 0, listA = [2,6,4], listB = [1,5], skipA = 3, skipB = 2
Output: No intersection
Explanation: From the head of A, it reads as [2,6,4]. From the head of B, it reads as [1,5]. Since the two lists do not intersect, intersectVal must be 0, while skipA and skipB can be arbitrary values.
Explanation: The two lists do not intersect, so return null.
```

**Constraints:**

- The number of nodes of `listA` is in the `m`.
- The number of nodes of `listB` is in the `n`.
- `1 <= m, n <= 3 * 10^4`
- `1 <= Node.val <= 10^5`
- `0 <= skipA <= m`
- `0 <= skipB <= n`
- `intersectVal` is `0` if `listA` and `listB` do not intersect.
- `intersectVal == listA[skipA] == listB[skipB]` if `listA` and `listB` intersect.

**Follow up:** Could you write a solution that runs in `O(m + n)` time and use only `O(1)` memory?
