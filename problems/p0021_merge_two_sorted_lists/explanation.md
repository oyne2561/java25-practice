# 21. Merge Two Sorted Lists 解説

コード: [Answer.java](Answer.java)（`./run.sh 21 a` で実行）

## 問題の言い換え

小さい順に並んだ2本の連結リストを、小さい順に並んだ1本のリストにまとめる問題です。新しいノードを作るのではなく、**既存のノードの `next` をつなぎ替えて** 1本にするのが本来の意図です。どちらか（または両方）が空リスト（`null`）のこともあります。

## 方針1: 愚直解（値を集めてソートし直す）

### 考え方

2本のリストを最後までたどって値をすべて `ArrayList` に入れ、ソートしてから新しいリストを作ります。「ソート済み」という条件を使わなくても解ける、一番素朴な方法です。

```java
List<Integer> values = new ArrayList<>();
for (ListNode cur = list1; cur != null; cur = cur.next) values.add(cur.val);
for (ListNode cur = list2; cur != null; cur = cur.next) values.add(cur.val);
Collections.sort(values);

ListNode dummy = new ListNode();
ListNode tail = dummy;
for (int v : values) {
    tail.next = new ListNode(v);
    tail = tail.next;
}
return dummy.next;
```

### 計算量

全ノード数を `N = m + n` とします。

- 時間: ソートが支配的で **O(N log N)**
- 空間: `ArrayList` と新しいノードで **O(N)**

### 何が無駄なのか

入力の2本は **すでにソート済み** なのに、その情報を捨ててもう一度ソートしています。また、元のノードを再利用せずに新しいノードを作っているので、メモリも余計に使います。

## 方針2: 最適解（ダミーノード + 2ポインタで反復）

### 考え方

2本の先頭を比べて **小さい方を結果の末尾につなぎ、そのリストを1つ進める**、を繰り返します。トランプの山を2つ並べて、上のカードの小さい方を取っていくイメージです。

結果リストの先頭がどちらになるかは最初の比較までわからないので、**ダミーノード**（値に意味のない仮の先頭）を置き、その後ろにつないでいきます。最後に `dummy.next` を返せば本当の先頭になります。

```
list1: 1 -> 2 -> 4
list2: 1 -> 3 -> 4

dummy -> 1(list1)                       list1: 2 -> 4      list2: 1 -> 3 -> 4
dummy -> 1 -> 1(list2)                  list1: 2 -> 4      list2: 3 -> 4
dummy -> 1 -> 1 -> 2                    list1: 4           list2: 3 -> 4
dummy -> 1 -> 1 -> 2 -> 3               list1: 4           list2: 4
dummy -> 1 -> 1 -> 2 -> 3 -> 4(list1)   list1: null        list2: 4
list1 が尽きたので残り(list2: 4)を丸ごとつなぐ
dummy -> 1 -> 1 -> 2 -> 3 -> 4 -> 4
```

```java
ListNode dummy = new ListNode();
ListNode tail = dummy;
while (list1 != null && list2 != null) {
    if (list1.val <= list2.val) {
        tail.next = list1;
        list1 = list1.next;
    } else {
        tail.next = list2;
        list2 = list2.next;
    }
    tail = tail.next;
}
tail.next = (list1 != null) ? list1 : list2;
return dummy.next;
```

片方が尽きたとき、もう片方の残りはすでにソート済みなので、**1回のつなぎ替えで丸ごとくっつけられます**。1つずつコピーする必要はありません。

### 別解: 再帰

「小さい方の先頭を選び、その `next` に『残りどうしをマージした結果』をつなぐ」と考えると、再帰で短く書けます。

```java
if (list1 == null) return list2;
if (list2 == null) return list1;
if (list1.val <= list2.val) {
    list1.next = recursive(list1.next, list2);
    return list1;
} else {
    list2.next = recursive(list1, list2.next);
    return list2;
}
```

コードは簡潔ですが、ノード1個につき1段の呼び出しが積まれるので、スタックを O(m + n) 使います。

### 計算量

- 時間: 各ノードを1回ずつ見るだけなので **O(m + n)**
- 空間: 反復版は変数数個だけなので **O(1)**、再帰版は呼び出しスタックで **O(m + n)**

## 計算量の比較

| 解法 | 時間 | 空間 | m = n = 50 のときの目安 |
| --- | --- | --- | --- |
| 愚直解（集めてソート） | O(N log N) | O(N) | 約 100 × 7 ≒ 700 回の比較 + 100 個の新ノード |
| 反復（ダミーノード） | O(m + n) | O(1) | 最大 100 回の比較、新ノードなし |
| 再帰 | O(m + n) | O(m + n) | 最大 100 回の比較、再帰 100 段 |

この問題の制約（各 50 ノード）では、どれでも一瞬で終わります。ただし **「ソート済みの2本を O(m + n) でまとめる」操作はマージソートの中心部分** なので、反復版を自分で書けるようにしておく価値があります。

## Java のポイント・つまずきやすい点

- **ダミーノード** を使わないと、「結果の先頭がまだ決まっていない（`null`）」場合の特別扱いが必要になり、コードが複雑になります。連結リストで「先頭が変わるかもしれない」問題では、まずダミーノードを検討しましょう。
- `tail = tail.next;` を忘れると、`tail` がずっとダミーのままで、`dummy.next` が毎回上書きされてしまいます。
- `list1.val` に触る前に、必ず `list1 != null` を確認します。空リストは `null` で表されるので、例2・例3のように入力が `null` でも動くかを必ず考えましょう。
- 比較を `<=` にすると、同じ値のとき `list1` のノードが先に来ます（安定なマージ）。`<` でも正解にはなりますが、`<=` にしておくのが定石です。
- 再帰版はノード数が数万を超えると `StackOverflowError` になる可能性があります。この問題（最大 100 ノード）では問題ありません。
