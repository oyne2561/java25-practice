# 543. Diameter of Binary Tree 解説

コード: [Answer.java](Answer.java)（`./run.sh 543 a` で実行）

## 問題の言い換え

木の中で一番遠く離れた2つのノードを選び、その間の **辺の数**（ノードの数ではない）を答える問題です。道は根を通らなくてもかまいません。

## 鍵となる観察

木の中のどんな道も、どこかに **一番上のノード（折り返し点）** が1つあります。道はそこから左の部分木へ下りる部分と、右の部分木へ下りる部分に分かれます。

そこで、高さを「そのノードから一番深い葉までのノード数（空の木は 0）」と決めると、

> ノード `v` を折り返し点とする最長の道の長さ（辺の数） = `height(v.left) + height(v.right)`

になります。左の子までの辺 1 本 + 左の部分木の中を下りる辺、と数えると、ちょうど左の高さぶんの辺になるからです（右も同じ）。

**直径 = すべてのノード `v` についての `height(v.left) + height(v.right)` の最大** です。

例1 `[1,2,3,4,5]` で根 1 を折り返し点にすると、左の高さ 2（2 → 4）+ 右の高さ 1（3）= 3 です。

## 方針1: 愚直解（各ノードで高さを計算し直す）

### 考え方

観察をそのままコードにします。各ノードで `height()` を呼んで左右の高さを計算し、子についても再帰して、全体の最大を取ります。

```java
public int bruteForce(TreeNode root) {
    if (root == null) {
        return 0;
    }
    int throughRoot = height(root.left) + height(root.right);
    return Math.max(throughRoot, Math.max(bruteForce(root.left), bruteForce(root.right)));
}

private int height(TreeNode node) {
    if (node == null) {
        return 0;
    }
    return 1 + Math.max(height(node.left), height(node.right));
}
```

### 計算量

- 時間: 各ノードで、その部分木全体をたどって高さを計算します。一直線の木だと 1 + 2 + … + n で **O(n^2)**。バランスした木なら O(n log n)
- 空間: 再帰の深さぶんなので **O(h)**（h = 木の高さ）

### 何が無駄か

根で `height(root.left)` を計算するとき、途中で左の部分木の **すべてのノードの高さ** がわかっています。それなのに結果を捨てて、子に再帰したときにまた同じ高さを計算し直しています。

## 方針2: 最適解（1回の DFS で高さと直径を同時に求める）

### 考え方

高さを計算する再帰 `depth()` の中で、**ついでに** 各ノードでの `left + right` を見て、最大値をフィールド `best` に記録します。

1. `null` なら高さ 0（base case）
2. 左右の子の高さ `left`、`right` を再帰で求める
3. `left + right`（このノードを折り返し点とする道の長さ）で `best` を更新する
4. 親には自分の高さ `1 + max(left, right)` を返す

**返す値（高さ）と、記録する値（直径の候補）が違う** ところがポイントです。親に伝えられるのは「片側に下りる一番長い道」だけで、左右両方を使う道は親を通って延ばせないからです。

```java
private int best;

private int depth(TreeNode node) {
    if (node == null) {
        return 0;
    }
    int left = depth(node.left);
    int right = depth(node.right);
    best = Math.max(best, left + right);
    return 1 + Math.max(left, right);
}
```

### 計算量

- 時間: 各ノードを1回ずつ訪れるだけなので **O(n)**
- 空間: 再帰の深さぶんなので **O(h)**

## 計算量の比較

| 解法 | 時間 | 空間 | n = 10^4 のときの目安 |
| --- | --- | --- | --- |
| 各ノードで高さを計算し直す | O(n^2) | O(h) | 一直線の木で約 5,000万回 |
| 1回の DFS | O(n) | O(h) | 約 1万回 |

[110. Balanced Binary Tree](../p0110_balanced_binary_tree/explanation.md) と同じく、「**高さを下から1回だけ返しながら、各ノードで必要な判定・記録をする**」形です。この形は「木の DP」と呼ばれ、木の問題でとてもよく使います。

## Java のポイント・つまずきやすい点

- **辺の数とノードの数を混同しない** ようにしましょう。ここでは高さをノード数で数えているので、`left + right` がそのまま辺の数になります。`left + right + 1` にするとノード数になってしまいます。
- 直径は根を通るとは限りません。根の片側だけがとても深い木では、根を通らない道が一番長くなることがあります。`height(root.left) + height(root.right)` だけを返すのは間違いです。
- Java のメソッドは値を1つしか返せないので、「高さ」は戻り値で、「これまでの最大の直径」はフィールド `best` で持っています。フィールドを使う場合は、**呼び出しのたびに `best = 0` で初期化** しないと、前の呼び出しの結果が残ってしまいます。フィールドの代わりに `int[] best = new int[1]` を引数で渡す書き方もあります。
- 一直線の木では h = n = 10^4 になり、再帰が 1万段積み重なります。Java の標準設定ならたいてい足りますが、偏った木で h = n になることは意識しておきましょう。
