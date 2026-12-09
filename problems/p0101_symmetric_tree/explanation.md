# 101. Symmetric Tree 解説

コード: [Answer.java](Answer.java)（`./run.sh 101 a` で実行）

## 問題の言い換え

木の中心に縦の鏡を置いたとき、左半分を映した姿が右半分とぴったり重なるかを調べる問題です。

言い換えると、**根の左の部分木と右の部分木が「左右反転した同じ木」になっているか** です。[100. Same Tree](../p0100_same_tree/explanation.md) の「2つの木が同じか」と似ていますが、比べる相手が **左右逆** になります。

例2 `[1,2,2,null,3,null,3]` は、左の 2 は右の子に 3、右の 2 も右の子に 3 を持っています。鏡写しなら右の 2 は **左の子** に 3 を持つはずなので `false` です。

## 方針1: 愚直解（再帰）

### 考え方

2つのノード `a`（左側）と `b`（右側）が鏡写しになっている条件は次のとおりです。

1. 両方 `null` → 鏡写し（`true`）
2. 片方だけ `null` → 形が違う（`false`）
3. 値が違う → `false`
4. それ以外 → **外側どうし**（`a.left` と `b.right`）と **内側どうし**（`a.right` と `b.left`）がそれぞれ鏡写しなら `true`

根そのものは鏡の上にあるので、`isMirror(root.left, root.right)` から始めます。

```java
private boolean isMirror(TreeNode a, TreeNode b) {
    if (a == null && b == null) {
        return true;
    }
    if (a == null || b == null) {
        return false;
    }
    if (a.val != b.val) {
        return false;
    }
    return isMirror(a.left, b.right) && isMirror(a.right, b.left);
}
```

### 計算量

- 時間: 各ノードを最大1回ずつ比べるので **O(n)**
- 空間: 再帰の深さぶんなので **O(h)**（h = 木の高さ）

### 何が問題か

計算量としてはこれで十分です。Follow-up は「再帰を使わずに書けるか」という問いなので、再帰の呼び出しスタックを **自分で持つキュー** に置き換えます。

## 方針2: 最適解（キューで反復）

### 考え方

「比べるべき2つのノード」を **ペアにしてキューに入れる** のがコツです。キューから2つずつ取り出して比べ、問題なければ次に比べるべきペア（外側どうし、内側どうし）を入れます。

```java
Queue<TreeNode> queue = new LinkedList<>();
queue.add(root.left);
queue.add(root.right);
while (!queue.isEmpty()) {
    TreeNode a = queue.poll();
    TreeNode b = queue.poll();
    if (a == null && b == null) {
        continue;
    }
    if (a == null || b == null || a.val != b.val) {
        return false;
    }
    queue.add(a.left);
    queue.add(b.right);
    queue.add(a.right);
    queue.add(b.left);
}
return true;
```

両方 `null` のペアは「この位置は一致」なので、`return true` ではなく `continue` で次のペアへ進みます。

### 計算量

- 時間: 各ノードを1回ずつキューに入れて取り出すので **O(n)**
- 空間: キューには最大で木の1段ぶん（最大で約 n/2 個）のノードが入るので **O(n)**

## 計算量の比較

| 解法 | 時間 | 空間 | n = 1000 のときの目安 |
| --- | --- | --- | --- |
| 再帰 | O(n) | O(h) | 最大 500 回の比較。深さは最悪 1000 |
| キューで反復 | O(n) | O(n) | 最大 500 回の比較。キューは最大で約 500 個 |

どちらも時間は O(n) です。再帰のほうが短く書けて読みやすいので、まずは再帰版を書けるようにしましょう。反復版は深い木でも `StackOverflowError` にならないのが利点です。

## Java のポイント・つまずきやすい点

- **`ArrayDeque` には `null` を入れられません**（`add(null)` で `NullPointerException`）。この解き方は `null` の子もキューに入れるので、`null` を入れられる `LinkedList` を使っています。`ArrayDeque` を使いたい場合は、`null` を入れる前にチェックする書き方にする必要があります。
- 比べる組み合わせを **外側どうし・内側どうし** にするのが最大のポイントです。`isMirror(a.left, b.left)` と書くと Same Tree の判定になってしまいます。
- null チェックを値の比較より先に書かないと `NullPointerException` になります。
- 制約でノード数は1以上なので `root` は `null` になりません。もし `null` がありうる問題なら、`root == null` のとき `true` を返す処理を最初に入れます。
