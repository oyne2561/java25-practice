# 111. Minimum Depth of Binary Tree 解説

コード: [Answer.java](Answer.java)（`./run.sh 111 a` で実行）

## 問題の言い換え

根から下りていき、**一番近い葉**（子を1つも持たないノード）にたどり着くまでに通るノードの数を答える問題です。空の木なら 0 です。

[104. Maximum Depth](../p0104_maximum_depth_of_binary_tree/explanation.md) の `max` を `min` に変えるだけ…と思いがちですが、**そのままでは間違い** です。

例2 `[2,null,3,null,4,null,5,null,6]` は右にだけ伸びた一直線の木です。根の左の子は `null` ですが、`null` は葉ではありません。葉は一番下の 6 だけなので、答えは `5` です。`1 + min(左, 右)` と書くと、左の `null` の深さ 0 を選んで `1` と答えてしまいます。

## 方針1: 愚直解（再帰DFS）

### 考え方

すべての葉までの深さを再帰で調べ、その最小を取ります。ただし「子が片方だけ」のノードに注意します。

- `null` → 0（base case）
- 左の子が `null` → 右だけを見る: `1 + minDepth(右)`
- 右の子が `null` → 左だけを見る: `1 + minDepth(左)`
- 両方ある → `1 + min(minDepth(左), minDepth(右))`

両方 `null`（葉）のときは2つ目の条件に入り、`1 + minDepth(null) = 1` になるので、葉の特別扱いは要りません。

```java
public int bruteForce(TreeNode root) {
    if (root == null) {
        return 0;
    }
    if (root.left == null) {
        return 1 + bruteForce(root.right);
    }
    if (root.right == null) {
        return 1 + bruteForce(root.left);
    }
    return 1 + Math.min(bruteForce(root.left), bruteForce(root.right));
}
```

### 計算量

- 時間: すべてのノードを1回ずつ訪れるので **O(n)**
- 空間: 再帰の深さぶんなので **O(h)**（h = 木の高さ）

### 何が無駄か

**最小** を知りたいのに、深い葉も含めて **木全体を最後まで調べています**。たとえば根のすぐ下に葉があり、反対側に 10 万段の枝が伸びていても、DFS はその枝を全部たどります。

さらに、この問題はノードが最大 `10^5` 個です。一直線の木だと再帰が 10 万段になり、Java の標準スタックでは `StackOverflowError` になるおそれがあります。

## 方針2: 最適解（BFS で最初の葉を探す）

### 考え方

根から近い順、つまり **1段ずつ** 調べます。BFS では浅い段のノードから順に見るので、**最初に見つかった葉が一番近い葉** です。その時点で段数を返して終わります。

段の数え方は 104 の BFS と同じで、ループの先頭で `queue.size()` を記録し、その数だけ取り出します。

```java
Queue<TreeNode> queue = new ArrayDeque<>();
queue.add(root);
int depth = 0;
while (!queue.isEmpty()) {
    depth++;
    int size = queue.size();
    for (int i = 0; i < size; i++) {
        TreeNode node = queue.poll();
        if (node.left == null && node.right == null) {
            return depth;
        }
        if (node.left != null) {
            queue.add(node.left);
        }
        if (node.right != null) {
            queue.add(node.right);
        }
    }
}
```

### 計算量

- 時間: 最悪（一番近い葉が最下段にあるとき）は全ノードを見るので **O(n)**。浅いところに葉があれば、それより深い段は一切見ずに終わる
- 空間: キューには最大で1段ぶんのノードが入るので **O(w)**（w = 一番広い段のノード数）。再帰を使わないので、深い木でもスタックあふれの心配がない

## 計算量の比較

| 解法 | 時間 | 空間 | n = 10^5 のときの目安 |
| --- | --- | --- | --- |
| 再帰DFS | O(n) | O(h) | 常に 10 万ノードを全部見る。一直線の木だと再帰 10 万段 |
| BFS | O(n) | O(w) | 浅い葉があればすぐ終わる。最悪でも 10 万回の poll |

最悪の計算量は同じですが、**「一番近いもの」を探すときは BFS が向いています**。BFS は近い順に調べるので、見つけた時点で答えが確定するからです。

## Java のポイント・つまずきやすい点

- **`null` の子は葉ではありません**。`1 + Math.min(左, 右)` だけで書くと、子が片方だけのノードで `null` 側の 0 を選んでしまい、例2 で `1` と答える間違いになります。
- 葉の判定は `node.left == null && node.right == null` です。
- BFS の `int size = queue.size();` はループの前に固定します。ループ条件に `queue.size()` を直接書くと、子を追加するたびに値が変わって段の区切りがずれます。
- `ArrayDeque` には `null` を入れられないので、子が `null` でないことを確認してから `add` します。
- 再帰の深さは木の高さ h で、偏った木では h = n です。この問題の上限 10^5 だと再帰版は環境によってスタックが足りなくなることがあるので、BFS のほうが安全です。
