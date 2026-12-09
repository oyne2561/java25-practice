# 112. Path Sum 解説

コード: [Answer.java](Answer.java)（`./run.sh 112 a` で実行）

## 問題の言い換え

根から出発して葉（子のないノード）まで下りる道をすべて考え、**道の上の値の合計がちょうど `targetSum` になる道が1本でもあるか** を答える問題です。

注意点が2つあります。

- 道は必ず **葉で終わる** 必要があります。途中のノードで合計が `targetSum` になっても、そこが葉でなければダメです
- 空の木には道が1本もないので、`targetSum = 0` でも `false` です（例3）

例1 では 5 → 4 → 11 → 2 の合計が 22 なので `true` です。

## 方針1: 愚直解（すべての道を集めてから調べる）

### 考え方

「根から葉までの道を全部書き出して、1本ずつ合計を計算する」という、問題文どおりの方法です。

1. 再帰で下りながら、今通っている道を `path` リストに記録する
2. 葉に着いたら `path` のコピーを `paths` に保存する
3. 戻るときに `path` の最後（自分）を取り除く（これを **バックトラック** と呼びます）
4. 全部集めたら、各道の合計を計算して `targetSum` と比べる

```java
private void collectPaths(TreeNode node, List<Integer> path, List<List<Integer>> paths) {
    if (node == null) {
        return;
    }
    path.add(node.val);
    if (node.left == null && node.right == null) {
        paths.add(new ArrayList<>(path));
    } else {
        collectPaths(node.left, path, paths);
        collectPaths(node.right, path, paths);
    }
    path.remove(path.size() - 1);
}
```

### 計算量

- 時間: 葉ごとに長さ最大 h の道をコピーし、あとで合計を計算するので **O(n × h)**（h = 木の高さ）。バランスした木なら葉は約 n/2 個、道の長さは約 log n なので O(n log n)
- 空間: 全部の道を保存するので **O(n × h)**

### 何が無駄か

知りたいのは「合計が `targetSum` になる道が **あるかどうか**」だけなのに、

- **道の中身をすべて保存** している（必要なのは合計だけ）
- 同じ根に近いノードの値を、道ごとに **何度も足し直している**
- 条件を満たす道が見つかっても、**全部集め終わるまで止まらない**

という無駄があります。

## 方針2: 最適解（残りを引きながら再帰する）

### 考え方

道の中身ではなく、「**あといくつ足せば `targetSum` になるか**（残り `remain`）」だけを持って下ります。

1. `null` なら道がないので `false`（base case）
2. 自分の値を引いて `remain = targetSum - root.val` を作る
3. 葉なら `remain == 0` かどうかが答え
4. 葉でなければ、左右の子に `remain` を渡して、どちらかが `true` なら `true`

```java
public boolean optimal(TreeNode root, int targetSum) {
    if (root == null) {
        return false;
    }
    int remain = targetSum - root.val;
    if (root.left == null && root.right == null) {
        return remain == 0;
    }
    return optimal(root.left, remain) || optimal(root.right, remain);
}
```

`||` は左側が `true` ならそこで止まる（短絡評価）ので、**左の部分木で見つかれば右は調べません**。

### 計算量

- 時間: 各ノードを最大1回ずつ訪れるので **O(n)**
- 空間: 再帰の深さぶんだけなので **O(h)**

## 計算量の比較

| 解法 | 時間 | 空間 | n = 5000 のときの目安 |
| --- | --- | --- | --- |
| すべての道を集める | O(n × h) | O(n × h) | バランスした木なら約 3万回の足し算。偏った形だと数百万回になることも |
| 残りを引きながら再帰 | O(n) | O(h) | 最大 5,000 回の訪問。見つかればそこで終わる |

「途中の状態を全部保存して最後に調べる」のではなく、「**答えに必要な情報（ここでは残り）だけを持って進む**」と、時間も空間も減らせます。

## Java のポイント・つまずきやすい点

- **葉の判定を忘れない**: `root == null` のときに `targetSum == 0` を返すと間違いです。例えば `root = [1,2], targetSum = 1` では、1 の右の子（`null`）で残りが 0 になりますが、1 は葉ではないので答えは `false` です。判定は必ず **葉（左右とも `null`）で** 行います。
- 値は負の数もありえます。「合計が `targetSum` を超えたら打ち切る」という工夫は、負の値で合計が減ることがあるので **使えません**。
- 方針1 のリストを保存するときは `new ArrayList<>(path)` で **コピー** します。`paths.add(path)` だと同じリストを共有してしまい、バックトラックで中身が消えていきます。
- 偏った木では h = n = 5000 になり、再帰が 5,000 段積み重なります。この規模なら Java の標準スタックで足ります。
