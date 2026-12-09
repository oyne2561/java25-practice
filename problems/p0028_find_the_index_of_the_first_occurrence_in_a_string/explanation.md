# 28. Find the Index of the First Occurrence in a String 解説

コード: [Answer.java](Answer.java)（`./run.sh 28 a` で実行）

## 問題の言い換え

文字列 `haystack` の中から部分文字列 `needle` を探し、最初に見つかった開始位置を返す問題です。Java の `haystack.indexOf(needle)` と同じものを自分で作ります。

以下、`n = haystack.length()`、`m = needle.length()` とします。

## 方針1: 愚直解（開始位置を全部試す）

### 考え方

`haystack` の開始位置 `start = 0, 1, 2, ...` のそれぞれについて、`needle` と先頭から1文字ずつ比べます。全 `m` 文字一致したらその `start` が答え、途中で食い違ったら次の開始位置に進みます。開始位置は `start + m <= n` の範囲だけ試せば十分です（それより後ろでは `needle` がはみ出す）。

```java
for (int start = 0; start + m <= n; start++) {
    int k = 0;
    while (k < m && haystack.charAt(start + k) == needle.charAt(k)) {
        k++;
    }
    if (k == m) {
        return start;
    }
}
return -1;
```

### 計算量

- 時間: 開始位置が `n - m + 1` 通り、それぞれ最大 `m` 文字比較するので **O((n - m + 1) * m)**。`m = n/2` のとき最悪で、およそ O(n^2)
- 空間: **O(1)**

### なぜ遅いのか

`haystack = "aaaaaaaaab"`, `needle = "aaab"` のような入力を考えます。開始位置 0 で `"aaa"` まで一致して `b` で食い違ったとき、愚直解は開始位置を1つずらして **また先頭の `a` から比べ直します**。でも「直前に `aaa` と一致した」という情報があれば、ずらした後も `aa` までは一致しているとわかるはずです。この情報を捨てているのが無駄です。

## 方針2: 最適解（KMP 法）

### 考え方

KMP 法（Knuth–Morris–Pratt 法）は、食い違ったときに「どこまで一致していたか」を活用して、**haystack 側の読み位置を絶対に戻さない** 探索方法です。

そのために、まず `needle` だけを使って `lps` という表を作ります。

- `lps[i]` = `needle` の先頭 `i + 1` 文字のうち、**接頭辞（先頭部分）と接尾辞（末尾部分）が一致する最大の長さ**（ただし全体そのものは除く）

例: `needle = "abab"` なら

| i | 先頭 i+1 文字 | 一致する接頭辞=接尾辞 | lps[i] |
| --- | --- | --- | --- |
| 0 | `a` | なし | 0 |
| 1 | `ab` | なし | 0 |
| 2 | `aba` | `a` | 1 |
| 3 | `abab` | `ab` | 2 |

探索中、`needle` の `k` 文字目まで一致していて次で食い違ったら、`k = lps[k - 1]` に戻します。「一致していた部分の末尾は、`needle` の先頭 `lps[k - 1]` 文字と同じ」なので、そこから比較を再開すればよいのです。

```java
int k = 0; // needle の何文字目まで一致しているか
for (int i = 0; i < n; i++) {
    while (k > 0 && haystack.charAt(i) != needle.charAt(k)) {
        k = lps[k - 1];
    }
    if (haystack.charAt(i) == needle.charAt(k)) {
        k++;
    }
    if (k == m) {
        return i - m + 1;
    }
}
```

`lps` 表の作り方も、実は「`needle` の中で `needle` 自身を探す」同じ形のループです（コードは Answer.java 参照）。

### 計算量

- 時間: 表の作成が O(m)、探索が O(n)。`while` で `k` が戻る回数の合計は、`k` が増えた回数の合計を超えないので、全体で **O(n + m)**
- 空間: `lps` 表のぶん **O(m)**

## 計算量の比較

| 解法 | 時間 | 空間 | n = 10^4, m = 5000 のときの最悪の目安 |
| --- | --- | --- | --- |
| 愚直解（開始位置を全部試す） | O((n - m + 1) * m) | O(1) | 約 2,500万回の文字比較 |
| KMP 法 | O(n + m) | O(m) | 約 3万回の文字比較 |

実際の LeetCode のテストでは愚直解でも十分間に合います。英語の文章のような普通の文字列では、たいてい1〜2文字目ですぐ食い違うので、愚直解でもほぼ O(n) で動くからです。KMP は「最悪ケースでも速い」ことを保証したいときに使います。

## Java のポイント・つまずきやすい点

- 実務では `haystack.indexOf(needle)` を使えば一発です。面接やこの練習では、`indexOf` を使わずに書けるかが問われます。
- `haystack.substring(start, start + m).equals(needle)` と書いても愚直解になりますが、`substring` は毎回新しい String を作る（String は不変なので、切り出すとコピーが作られる）ので、`charAt` で直接比べる方がメモリの無駄がありません。
- ループ条件は `start <= n - m`（または `start + m <= n`）です。`start < n` にすると `charAt(start + k)` が範囲外になります。
- KMP の `lps` は `i = 1` から始めます。`lps[0]` は常に 0 です（1文字だけでは「全体を除く接頭辞＝接尾辞」は存在しない）。
