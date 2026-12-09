# 203. Remove Linked List Elements 解説

コード: [Answer.java](Answer.java)（`./run.sh 203 a` で実行）

## 問題の言い換え

連結リストから、値が `val` のノードを全部取り除く問題です。例3（`[7,7,7,7]` から 7 を消す）のように **先頭ノードが消える** ことや、全部消えて空リスト（`null`）になることもあるので、返す先頭が元の `head` とは限りません。

ノードの削除は、**消したいノードの1つ前** の `next` をつなぎ替えて行います。

```
削除前:  A -> B -> C        （B を消したい）
A.next = A.next.next;
削除後:  A ------> C
```

## 方針1: 愚直解（残す値を集めて作り直す）

### 考え方

リストを1回たどって `val` 以外の値を `ArrayList` に集め、その値で新しいリストを作ります。つなぎ替えを考えなくてよいので、一番間違えにくい方法です。

```java
List<Integer> kept = new ArrayList<>();
for (ListNode cur = head; cur != null; cur = cur.next) {
    if (cur.val != val) kept.add(cur.val);
}
ListNode dummy = new ListNode();
ListNode tail = dummy;
for (int v : kept) {
    tail.next = new ListNode(v);
    tail = tail.next;
}
return dummy.next;
```

### 計算量

- 時間: 2回たどるだけなので **O(n)**
- 空間: `ArrayList` と新しいノードで **O(n)**

### 何が無駄なのか

時間は O(n) で十分ですが、**元のノードを使い回せるのに、全部コピーして作り直しています**。消すべきノードの前後をつなぎ替えるだけで済むので、追加メモリは本来いりません。

## 方針2: 最適解（ダミーノードでその場で削除）

### 考え方

「1つ前のノード」を使って削除しますが、**先頭ノードには1つ前がありません**。そこで、先頭の前に **ダミーノード** を置きます。こうすると先頭も「ダミーの次のノード」として、ほかのノードと同じ手順で消せます。

`prev` をダミーから始めて、

- `prev.next` の値が `val` → `prev.next = prev.next.next` で飛ばす（`prev` は **進めない**）
- そうでない → `prev` を1つ進める

```
例3: val = 7

dummy -> 7 -> 7 -> 7 -> 7     prev = dummy, 次が 7 → 飛ばす
dummy -> 7 -> 7 -> 7          prev = dummy, 次が 7 → 飛ばす
dummy -> 7 -> 7               prev = dummy, 次が 7 → 飛ばす
dummy -> 7                    prev = dummy, 次が 7 → 飛ばす
dummy -> null                 prev.next == null → 終了、dummy.next（null）を返す
```

```java
ListNode dummy = new ListNode(0, head);
ListNode prev = dummy;
while (prev.next != null) {
    if (prev.next.val == val) {
        prev.next = prev.next.next;
    } else {
        prev = prev.next;
    }
}
return dummy.next;
```

最後に返すのは `head` ではなく **`dummy.next`** です。先頭が消えた場合、`head` は消されたノードを指したままだからです。

### 別解: 再帰

「後ろの部分から `val` を消したリスト」を先に作り、自分が `val` なら自分を飛ばしてそれを返す、と考えると再帰で書けます。

```java
if (head == null) return null;
head.next = recursive(head.next, val);
return (head.val == val) ? head.next : head;
```

短く書けますが、ノード数の分だけ呼び出しが積み重なり、スタックを O(n) 使います。

### 計算量

- 時間: 各ノードを1回ずつ見るので **O(n)**
- 空間: ダミー版は **O(1)**、再帰版は呼び出しスタックで **O(n)**

## 計算量の比較

| 解法 | 時間 | 空間 | n = 10^4 のときの目安 |
| --- | --- | --- | --- |
| 愚直解（作り直す） | O(n) | O(n) | 1万回の走査 × 2、最大 1万個の新ノード |
| ダミーノード | O(n) | O(1) | 1万回の走査、追加メモリはダミー1個 |
| 再帰 | O(n) | O(n) | 1万回の走査、再帰 1万段 |

時間はどれも O(n) なので、違いはメモリです。連結リストの問題では「新しく作らず、つなぎ替えで済ませる」のが基本です。

## Java のポイント・つまずきやすい点

- **ダミーノードを使わない場合** は、まず「先頭が `val` の間は `head = head.next`」で先頭を処理し、そのあとで残りを処理する、と2段階に書く必要があります。ダミーノードを使えばこの特別扱いが不要になります。
- 削除したときに `prev` まで進めてしまうと、`[1,6,6]` のように `val` が連続する場合に1つ消し残します。**削除したら進めない、削除しなかったら進める** のどちらか一方だけにしましょう。
- `prev.next.val` に触る前に、ループ条件で `prev.next != null` を確認しています。空リスト（例2）でも、ダミーの `next` が `null` なのですぐにループを抜けて `null` を返します。
- 再帰版はノード数が `10^4` あるので、環境によっては `StackOverflowError` の心配があります。Java のデフォルトのスタックではこの程度なら通ることが多いですが、ノード数がもっと多い問題では反復で書くのが安全です。
