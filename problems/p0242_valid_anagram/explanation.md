# 242. Valid Anagram 解説

コード: [Answer.java](Answer.java)（`./run.sh 242 a` で実行）

## 問題の言い換え

2つの文字列が **同じ文字を同じ個数ずつ** 使っているかを判定する問題です。並び順は関係ありません。`"anagram"` と `"nagaram"` はどちらも `a` が3個、`n`, `g`, `r`, `m` が1個ずつなので true です。

長さが違えば絶対にアナグラムではないので、最初に長さを比べて false を返せます。

## 方針1: 素直な解法（ソートして比べる）

### 考え方

アナグラムは「並べ替えたら同じになる」ものなので、両方を **同じルールで並べ替え（ソート）** れば、まったく同じ文字列になるはずです。

- `"anagram"` → `"aaagmnr"`
- `"nagaram"` → `"aaagmnr"` → 一致するので true

```java
char[] a = s.toCharArray();
char[] b = t.toCharArray();
Arrays.sort(a);
Arrays.sort(b);
return Arrays.equals(a, b);
```

### 計算量

- 時間: ソートが **O(n log n)**
- 空間: `toCharArray` で配列をコピーするので **O(n)**

### なぜ遅いのか

知りたいのは「各文字が何個あるか」だけなのに、ソートで **文字の並び順まで決めて** います。並び順を決める作業に log n 倍の手間がかかっています。

## 方針2: 最適解（int[26] で個数を数える）

### 考え方

英小文字は `a`〜`z` の26種類しかないので、大きさ26の配列で各文字の個数を数えられます。`c - 'a'` で `'a'` → 0、`'b'` → 1、…、`'z'` → 25 という添字に変換します。

- `s` の文字はカウントを **+1**
- `t` の文字はカウントを **-1**
- 最後にすべて 0 なら、同じ文字を同じ個数ずつ使っている

```java
int[] count = new int[26];
for (int i = 0; i < s.length(); i++) {
    count[s.charAt(i) - 'a']++;
    count[t.charAt(i) - 'a']--;
}
for (int c : count) {
    if (c != 0) {
        return false;
    }
}
return true;
```

長さが同じことを先に確認しているので、`s` と `t` を同じループで処理できます。

### 計算量

- 時間: 文字列を1回ずつ走査し、26個を確認するだけなので **O(n)**
- 空間: 配列の大きさは入力に関係なく 26 で一定なので **O(1)**

## 発展: Unicode 文字が含まれる場合

日本語や絵文字などを含む場合、文字の種類が膨大なので `int[26]` は使えません。代わりに **HashMap で「文字 → 個数」** を数えます。

```java
Map<Integer, Integer> count = new HashMap<>();
s.codePoints().forEach(cp -> count.merge(cp, 1, Integer::sum));
t.codePoints().forEach(cp -> count.merge(cp, -1, Integer::sum));
```

ここで `charAt` ではなく `codePoints()` を使うのがポイントです。Java の `char` は16ビットで、絵文字などの一部の文字は **`char` 2つ（サロゲートペア）** で1文字を表します。`charAt` で1つずつ数えると、1文字を半分に割って数えてしまいます。`codePoints()` なら本当の1文字（コードポイント）単位で取り出せます。

時間は O(n)、空間は文字の種類数 k に比例して O(k) です。

## 計算量の比較

| 解法 | 時間 | 空間 | n = 5 * 10^4 のときの目安 |
| --- | --- | --- | --- |
| ソートして比較 | O(n log n) | O(n) | 約 160万回の比較（2つの文字列をソート） |
| int[26] カウント | O(n) | O(1) | 約 10万回の配列操作 |
| HashMap カウント（Unicode 対応） | O(n) | O(k) | 約 10万回の HashMap 操作（配列より数倍遅い） |

## Java のポイント・つまずきやすい点

- `s.charAt(i) - 'a'` は `char` 同士の引き算で、結果は `int` になります。`'c' - 'a'` は `99 - 97 = 2` です。
- `int[26]` と `HashMap<Character, Integer>` は同じ「文字 → 個数」の表ですが、配列は添字で直接アクセスするので非常に速く、ボクシング（`char`/`int` を `Character`/`Integer` に包む処理）も起きません。**文字の種類が少なく決まっているなら配列、種類が多い・決まっていないなら HashMap** と使い分けます。
- `Arrays.equals(a, b)` は配列の中身を比べます。`a == b` や `a.equals(b)` は「同じ配列オブジェクトか」を比べるので、中身が同じでも false になります。
- `map.merge(key, 1, Integer::sum)` は「key がなければ 1 を入れ、あれば今の値に 1 を足す」という意味で、カウントによく使う書き方です。`map.put(key, map.getOrDefault(key, 0) + 1)` と同じです。
