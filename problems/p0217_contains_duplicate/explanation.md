# 217. Contains Duplicate 解説

コード: [Answer.java](Answer.java)（`./run.sh 217 a` で実行）

## 問題の言い換え

配列の中に **同じ値が2つ以上あるかどうか** を true / false で答える問題です。どの値が何回出てくるかまでは必要なく、1組でも見つかればすぐ true を返せます。

## 方針1: 愚直解（全ペアを比べる）

### 考え方

すべての組み合わせ `(i, j)`（`i < j`）について `nums[i] == nums[j]` かどうかを調べます。1組でも等しければ true、最後まで見つからなければ false です。

```java
for (int i = 0; i < nums.length; i++) {
    for (int j = i + 1; j < nums.length; j++) {
        if (nums[i] == nums[j]) {
            return true;
        }
    }
}
return false;
```

### 計算量

- 時間: ペアの数は `n(n-1)/2` なので **O(n^2)**
- 空間: **O(1)**

### なぜ遅いのか

`nums[i]` を固定したとき、「同じ値が他にあるか」を毎回配列全体から探しています。この **探す部分が O(n)** なので全体で O(n^2) になります。

### 改善案: ソートして隣同士を比べる

ソートすると **同じ値は必ず隣に並ぶ** ので、隣同士を1回比べるだけで済みます。

```java
Arrays.sort(nums);
for (int i = 1; i < nums.length; i++) {
    if (nums[i] == nums[i - 1]) {
        return true;
    }
}
return false;
```

時間はソートの **O(n log n)**、空間は `Arrays.sort` 内部の **O(log n)** 程度です。追加メモリをほとんど使わないのが利点ですが、**入力配列の順番を書き換えてしまう** 点に注意が必要です。

## 方針2: 最適解（HashSet）

### 考え方

「これまでに見た値」を `HashSet` に覚えながら左から見ていきます。今の値がすでに Set にあれば重複です。`HashSet` の検索・追加は **平均 O(1)** なので、探す部分が速くなります。

`HashSet.add` は「追加できたら true、すでにあったら false」を返すので、検索と追加を1回で行えます。

```java
Set<Integer> seen = new HashSet<>();
for (int x : nums) {
    if (!seen.add(x)) {
        return true;
    }
}
return false;
```

### 計算量

- 時間: 1回走査し、Set の操作は平均 O(1) なので **O(n)**
- 空間: Set に最大 n 個入るので **O(n)**

## 計算量の比較

| 解法 | 時間 | 空間 | n = 10^5 のときの目安 |
| --- | --- | --- | --- |
| 愚直解（全ペア） | O(n^2) | O(1) | 約 50億回の比較（時間切れ） |
| ソート + 隣を比較 | O(n log n) | O(log n) | 約 170万回の比較 |
| HashSet | O(n) | O(n) | 約 10万回の Set 操作 |

n が 10^5 なので愚直解は時間切れになります。ソート解と HashSet 解はどちらも十分速く、「メモリを節約したいならソート、速さ優先なら HashSet」という使い分けになります。

## Java のポイント・つまずきやすい点

- `seen.contains(x)` で調べてから `seen.add(x)` するより、`add` の返り値を使うほうが Set の操作が1回で済みます。
- `Arrays.sort(nums)` は **引数の配列そのものを並べ替えます**（新しい配列を返すのではありません）。元の順番が必要なら `nums.clone()` してからソートします。
- 「重複があるか」だけなら、`Arrays.stream(nums).distinct().count() != nums.length` のように1行でも書けますが、重複を見つけた時点で止まらないので、最悪の速さは HashSet 解と同じでも平均的には遅くなります。
