# 206. Reverse Linked List 解説

コード: [Answer.java](Answer.java)（`./run.sh 206 a` で実行）

## 問題の言い換え

`1 -> 2 -> 3` を `3 -> 2 -> 1` にする問題です。値を入れ替えるのではなく、**各ノードの `next` の向きを逆にする** と考えるのが本来の解き方です。

```
before:  1 -> 2 -> 3 -> null
after:   null <- 1 <- 2 <- 3      （3 が新しい先頭）
```

連結リストの問題の中で最も基本的な操作で、ほかの問題（234 回文判定、92 区間の反転、25 k個ずつ反転など）の部品としてもよく使います。

## 方針1: 愚直解（スタックに積んで作り直す）

### 考え方

スタックは「最後に入れたものが最初に出てくる」ので、値を順に積んで取り出せば逆順になります。取り出した順に新しいノードを作ってつなげます。

```java
Deque<Integer> stack = new ArrayDeque<>();
for (ListNode cur = head; cur != null; cur = cur.next) {
    stack.push(cur.val);
}
ListNode dummy = new ListNode();
ListNode tail = dummy;
while (!stack.isEmpty()) {
    tail.next = new ListNode(stack.pop());
    tail = tail.next;
}
return dummy.next;
```

### 計算量

- 時間: 積むのと取り出すので2回たどるだけなので **O(n)**
- 空間: スタックと新しいノードで **O(n)**

### 何が無駄なのか

時間は O(n) で十分ですが、**元のノードを使わずに全部作り直しています**。各ノードの `next` の向きを変えるだけなら、追加メモリはほぼいりません。

## 方針2: 最適解（反復: next の向きを1つずつ変える）

### 考え方

3つの変数を使います。

- `prev`: すでに逆順にし終わった部分の先頭（最初は `null`）
- `cur`: いま向きを変えようとしているノード
- `next`: `cur` の元の次のノード（向きを変えると失われるので、先に退避しておく）

各ステップで「`next` を退避 → `cur.next` を `prev` に向ける → `prev` と `cur` を1つずつ進める」を行います。

```
初期:   prev=null  cur=1    1 -> 2 -> 3 -> null

1回目:  next=2, 1.next=null
        null <- 1    2 -> 3 -> null        prev=1, cur=2

2回目:  next=3, 2.next=1
        null <- 1 <- 2    3 -> null        prev=2, cur=3

3回目:  next=null, 3.next=2
        null <- 1 <- 2 <- 3                prev=3, cur=null → 終了

prev（=3）が新しい先頭
```

```java
ListNode prev = null;
ListNode cur = head;
while (cur != null) {
    ListNode next = cur.next;
    cur.next = prev;
    prev = cur;
    cur = next;
}
return prev;
```

ループが終わったとき `cur` は `null` なので、返すのは **`prev`** です。

### 別解: 再帰

「`head.next` 以降を逆順にしてもらい、最後に `head` をその末尾につなぐ」と考えます。

```
recursive(1 -> 2 -> 3)
  recursive(2 -> 3) が 3 -> 2 を返す（2.next は null、1.next はまだ 2 を指している）
  1.next.next = 1   つまり 2.next = 1    →  3 -> 2 -> 1
  1.next = null                         →  1 が末尾になる
```

```java
if (head == null || head.next == null) {
    return head;
}
ListNode newHead = recursive(head.next);
head.next.next = head;
head.next = null;
return newHead;
```

`head.next.next = head` が分かりにくいところです。逆順にした後も `head.next` は元の次のノード（いまは逆順部分の **末尾**）を指したままなので、その末尾ノードの `next` を自分に向けています。

### 計算量

- 時間: 各ノードを1回ずつ処理するので **O(n)**
- 空間: 反復版は変数数個だけなので **O(1)**、再帰版は呼び出しスタックで **O(n)**

## 計算量の比較

| 解法 | 時間 | 空間 | n = 5000 のときの目安 |
| --- | --- | --- | --- |
| 愚直解（スタック） | O(n) | O(n) | 5000回の push/pop、5000個の新ノード |
| 反復 | O(n) | O(1) | 5000回のつなぎ替え、追加メモリなし |
| 再帰 | O(n) | O(n) | 5000回のつなぎ替え、再帰 5000段 |

時間はどれも同じなので、違いはメモリです。面接などでは **反復版を何も見ずに書ける** ようにしておくのがおすすめです。

## Java のポイント・つまずきやすい点

- 反復版で `ListNode next = cur.next;` を先に書かないと、`cur.next = prev;` の時点で元の次のノードへの参照が失われ、それ以降をたどれなくなります。**「退避 → 向き変更 → 前進」** の順番を体で覚えましょう。
- 返すのは `head` ではなく `prev` です。`head` は元の先頭、つまり逆順後の **末尾** ノードを指しています。
- 再帰版で `head.next = null;` を忘れると、元の先頭ノード（逆順後の末尾）の `next` が2番目のノードを指したままになり、`1 <-> 2` の **循環** ができてしまいます。
- 空リスト（`head == null`）は、反復版ではループに入らず `prev = null` を返し、再帰版では最初の `if` で `null` を返します。どちらも特別扱いは不要です。
- 再帰の深さはノード数と同じ（最大 5000）です。Java のデフォルトスタックで通りますが、ノード数がもっと多い場合は `StackOverflowError` に注意が必要です。
- スタックには `Stack` クラスではなく `ArrayDeque`（`Deque` インタフェース）を使うのが Java では推奨されています。`Stack` は古いクラスで、不要な同期処理があるためです。
