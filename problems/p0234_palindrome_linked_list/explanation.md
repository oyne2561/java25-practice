# 234. Palindrome Linked List 解説

コード: [Answer.java](Answer.java)（`./run.sh 234 a` で実行）

## 問題の言い換え

連結リストの値の並びが、前から読んでも後ろから読んでも同じかどうかを判定する問題です（`[1,2,2,1]` や `[1,2,3,2,1]` は回文、`[1,2]` は回文ではない）。

配列なら両端から2つの添字で挟み込んで比べれば終わりですが、**単方向連結リストは後ろから前に戻れません**。ここをどう克服するかがポイントです。ノードは必ず1個以上あります。

## 方針1: 愚直解（ArrayList にコピーして両端から比べる）

### 考え方

後ろから戻れないなら、**戻れる入れ物（配列）にコピーしてしまえばよい** という発想です。値を `ArrayList` に移したあと、左端 `left` と右端 `right` から中央に向かって比べます。

```
values: [1, 2, 2, 1]
         L        R    1 == 1 → 内側へ
            L  R       2 == 2 → 内側へ
            R  L       left >= right → 終了、true
```

```java
List<Integer> values = new ArrayList<>();
for (ListNode cur = head; cur != null; cur = cur.next) {
    values.add(cur.val);
}
int left = 0;
int right = values.size() - 1;
while (left < right) {
    if (!values.get(left).equals(values.get(right))) {
        return false;
    }
    left++;
    right--;
}
return true;
```

### 計算量

- 時間: コピーで n 回、比較で n/2 回なので **O(n)**
- 空間: 全部の値をコピーするので **O(n)**

### 何が無駄なのか

時間は O(n) で十分ですが、**リスト全体をコピーするメモリ O(n)** を使っています。発展問題では、これを O(1) にすることが求められています。

## 方針2: 最適解（後半を反転して前半と比べる）

### 考え方

後ろから戻れないなら、**後半部分の向きをひっくり返せば、後ろから前へたどれる** ようになります。手順は3つです。

1. **中央を見つける**: 1歩ずつ進む `slow` と2歩ずつ進む `fast`（141 と同じ考え方）を使うと、`fast` が末尾に着いたとき `slow` は真ん中に来ます。
2. **後半を反転する**: `slow.next` 以降を、206 Reverse Linked List の方法で逆順にします。
3. **比べる**: 前半の先頭と、反転した後半の先頭から1つずつ比べます。

```
例: 1 -> 2 -> 2 -> 1

1. slow/fast で前半の末尾を探す
   slow=1(1個目) fast=1(1個目)
   slow=2(2個目) fast=2(3個目)   fast.next.next が null なので停止
   → slow（2個目のノード）が前半の末尾

2. slow.next 以降（2 -> 1）を反転
   前半: 1 -> 2         後半(反転): 1 -> 2

3. 先頭から比べる
   1 == 1, 2 == 2 → 後半を最後まで比べ終わったので true
```

奇数個（`1 -> 2 -> 3 -> 2 -> 1`）のときは、`slow` が真ん中の `3` で止まり、後半は `2 -> 1`（反転して `1 -> 2`）になります。真ん中の `3` は前半側に入りますが、比較は **後半の長さぶんだけ** 行うので、真ん中の値は比べずに済みます（真ん中は何でも回文に影響しません）。

```java
ListNode slow = head;
ListNode fast = head;
while (fast.next != null && fast.next.next != null) {
    slow = slow.next;
    fast = fast.next.next;
}

ListNode secondHead = reverse(slow.next);
boolean result = true;
ListNode p1 = head;
ListNode p2 = secondHead;
while (p2 != null) {
    if (p1.val != p2.val) {
        result = false;
        break;
    }
    p1 = p1.next;
    p2 = p2.next;
}

slow.next = reverse(secondHead); // 元に戻す
return result;
```

最後に後半をもう一度反転して元の形に戻しています。LeetCode の判定には影響しませんが、**入力を壊したまま返さない** のは実務でも大事なマナーです（呼び出し側が後でそのリストを使うかもしれません）。

### 計算量

- 時間: 中央探しで n/2、反転で n/2、比較で n/2、元に戻すので n/2 回なので **O(n)**
- 空間: ポインタ数個だけなので **O(1)**

## 計算量の比較

| 解法 | 時間 | 空間 | n = 10^5 のときの目安 |
| --- | --- | --- | --- |
| ArrayList にコピー | O(n) | O(n) | 約 15万回の操作、10万個の Integer を保持 |
| 後半反転 | O(n) | O(1) | 約 20万回のポインタ操作、追加メモリなし |

時間はどちらも O(n) で、実際の速さも大差ありません。最適解は **メモリ O(1)** と引き換えにコードが長くなり、さらに入力を一時的に書き換えます。実務なら読みやすい方法1を選ぶことも多いですが、「中央探し」「反転」という連結リストの定番テクニックを組み合わせる練習として、方法2はとても良い題材です。

## Java のポイント・つまずきやすい点

- `List<Integer>` の要素どうしを `values.get(left) == values.get(right)` で比べると、**参照の比較** になります。Java は -128〜127 の `Integer` をキャッシュしているので、この問題（値は 0〜9）では偶然正しく動きますが、大きい値だと同じ値でも `false` になります。`Integer` どうしは `equals` で比べる習慣をつけましょう。一方、`p1.val != p2.val` は `int` どうしなので `!=` で問題ありません。
- 中央探しのループ条件を `fast != null && fast.next != null` にすると、偶数個のとき `slow` が後半の先頭まで進みます。それでも解けますが、反転する範囲が変わるので注意が必要です。ここでは `fast.next != null && fast.next.next != null` にして、`slow` を **前半の末尾** に止めています（ノードが1個以上あるので `fast` は `null` になりません）。
- 比較ループの条件は `p2 != null`（後半側）にします。前半の方が1つ長い（奇数個の真ん中を含む）ことがあるので、`p1 != null` にすると、`p2` がすでに `null` になったあとで `p2.val` を読んで `NullPointerException` になります。
- `reverse` は 206 と同じ処理です。何度も使う操作は private メソッドに切り出しておくと、読みやすく間違いも減ります。
