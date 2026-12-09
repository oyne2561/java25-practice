# 350. Intersection of Two Arrays II 解説

コード: [Answer.java](Answer.java)（`./run.sh 350 a` で実行）

## 問題の言い換え

2つの配列に **共通して含まれる要素を、重複も含めて** 集める問題です。ある値が `nums1` に3回、`nums2` に2回出てくるなら、結果にはその値を **少ないほうの 2回** 入れます。結果の順番は自由です。

（「II」が付かない 349. Intersection of Two Arrays は、重複を除いて1回ずつ返す問題です。）

以下、`nums1` の長さを `n`、`nums2` の長さを `m` とします。

## 方針1: 愚直解（1つずつ相手を探す）

### 考え方

`nums1` の各要素 `x` について、`nums2` の中から「`x` と等しく、まだ使っていない要素」を探します。見つかったらその要素を使用済みにして、`x` を結果に加えます。使用済みフラグがないと、同じ `nums2` の要素を何度も使ってしまいます。

```java
boolean[] used = new boolean[nums2.length];
int[] result = new int[Math.min(nums1.length, nums2.length)];
int k = 0;
for (int x : nums1) {
    for (int j = 0; j < nums2.length; j++) {
        if (!used[j] && nums2[j] == x) {
            used[j] = true;
            result[k] = x;
            k++;
            break;
        }
    }
}
return Arrays.copyOf(result, k);
```

結果の個数は最大でも短いほうの配列の長さなので、その大きさの配列を用意しておき、最後に `Arrays.copyOf` で先頭 `k` 個を切り出します。

### 計算量

- 時間: `nums1` の各要素について `nums2` 全体を探すので **O(n * m)**
- 空間: 使用済みフラグで **O(m)**（返り値の分は除く）

### なぜ遅いのか

「`nums2` に `x` が残っているか」を毎回 `nums2` 全体から探しているからです。各値が「あと何個残っているか」を数えておけば、探す必要がなくなります。

## 方針2: 最適解（HashMap で回数を数える）

### 考え方

1. `nums1` の「値 → 出現回数」を `HashMap` で数える
2. `nums2` を左から見て、その値の残り回数が 1 以上なら、結果に加えて回数を 1 減らす

回数を減らすことで、「少ないほうの回数」だけ自然に拾われます。

`nums1 = [4,9,5], nums2 = [9,4,9,8,4]` の場合、`count = {4:1, 9:1, 5:1}` から始めて:

| nums2 の値 | 残り回数 | 操作 | 結果 |
| --- | --- | --- | --- |
| 9 | 1 | 使う（9 の残り 0） | [9] |
| 4 | 1 | 使う（4 の残り 0） | [9, 4] |
| 9 | 0 | 使わない | [9, 4] |
| 8 | 0（なし） | 使わない | [9, 4] |
| 4 | 0 | 使わない | [9, 4] |

例の出力は `[4,9]` ですが、順番は自由なので `[9, 4]` も正解です。

```java
Map<Integer, Integer> count = new HashMap<>();
for (int x : nums1) {
    count.merge(x, 1, Integer::sum);
}
int[] result = new int[Math.min(nums1.length, nums2.length)];
int k = 0;
for (int x : nums2) {
    int c = count.getOrDefault(x, 0);
    if (c > 0) {
        count.put(x, c - 1);
        result[k] = x;
        k++;
    }
}
return Arrays.copyOf(result, k);
```

### 計算量

- 時間: 両方を1回ずつ走査し、Map の操作は平均 O(1) なので **O(n + m)**
- 空間: Map に最大 n 種類入るので **O(n)**（返り値の分は除く）

## 計算量の比較

| 解法 | 時間 | 空間（返り値を除く） | n = m = 1000 のときの目安 |
| --- | --- | --- | --- |
| 愚直解（1つずつ探す） | O(n * m) | O(m) | 最大 約 100万回の比較 |
| HashMap で数える | O(n + m) | O(n) | 約 2,000回の Map 操作 |
| ソート + 2つのポインタ | O(n log n + m log m) | O(log n + log m) | 約 2万回の比較 |

## 発展問題について

- **配列がすでにソートされていたら?** 両方の先頭から2つのポインタで進めます（`Answer.java` の `sortTwoPointers`）。小さいほうのポインタを進め、等しければ結果に加えて両方進めます。ソート済みならソートの手間がなくなり、時間 **O(n + m)**・追加メモリ **O(1)** です。
- **`nums1` が `nums2` よりずっと小さかったら?** 小さいほうの `nums1` で HashMap を作り、大きいほうの `nums2` を流し読みします（最適解はすでにこの形です）。Map のメモリが小さいほうのサイズで済みます。
- **`nums2` がディスク上にあってメモリに全部載らなかったら?** `nums1` で HashMap を作っておき、`nums2` を少しずつ読み込みながら（チャンクごとに）照合します。最適解は `nums2` を前から1回読むだけなので、そのまま使えます。両方とも大きすぎる場合は、ディスク上でソート（外部ソート）してから2つのポインタで照合します。

## Java のポイント・つまずきやすい点

- Java の配列は後から長さを変えられないので、「最大サイズで作って最後に `Arrays.copyOf(result, k)` で切り詰める」か、`List<Integer>` に集めて `list.stream().mapToInt(Integer::intValue).toArray()` で `int[]` に変換します。
- 値の範囲が `0〜1000` と小さいので、HashMap の代わりに `int[] count = new int[1001];` を使うこともできます。こちらのほうが速く、オートボクシング（`int` を `Integer` に包む処理）も起きません。
- `sortTwoPointers` は `Arrays.sort` で **入力配列を書き換えます**。元の配列を残したい場合は `clone()` してからソートしましょう。
