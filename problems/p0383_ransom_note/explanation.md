# 383. Ransom Note 解説

コード: [Answer.java](Answer.java)（`./run.sh 383 a` で実行）

## 問題の言い換え

`magazine` に含まれる文字を **それぞれ1回ずつだけ** 使って、`ransomNote` を作れるかを判定する問題です。並び順は関係なく、「`ransomNote` で必要な各文字の個数が、`magazine` にある個数以下か」がわかれば答えが出ます。

例2 `ransomNote = "aa", magazine = "ab"` では、`a` が2個必要なのに `magazine` には1個しかないので false です。

以下、`r = ransomNote.length()`、`m = magazine.length()` とします。

## 方針1: 愚直解（1文字ずつ雑誌から探して切り抜く）

### 考え方

実際に雑誌から文字を切り抜く様子をそのままコードにします。

1. `ransomNote` の文字 `c` を1つずつ見る
2. `magazine` の先頭から、**まだ使っていない** `c` を探す
3. 見つかれば「使用済み」の印を付け、見つからなければ false

使用済みかどうかは、`magazine` と同じ長さの `boolean` 配列で管理します。

```java
boolean[] used = new boolean[magazine.length()];
for (int i = 0; i < ransomNote.length(); i++) {
    char c = ransomNote.charAt(i);
    boolean found = false;
    for (int j = 0; j < magazine.length(); j++) {
        if (!used[j] && magazine.charAt(j) == c) {
            used[j] = true;
            found = true;
            break;
        }
    }
    if (!found) {
        return false;
    }
}
return true;
```

### 計算量

- 時間: `ransomNote` の各文字について `magazine` を最大 m 文字探すので **O(r * m)**
- 空間: `used` 配列のぶん **O(m)**

### なぜ遅いのか

`ransomNote = "aaaa...a"`（a が10万個）、`magazine` も a が10万個のような入力では、毎回 `magazine` の先頭から「使用済みの a」を読み飛ばしながら探すことになります。必要なのは **各文字が何個残っているか** だけなのに、文字の位置まで管理しているのが無駄です。

## 方針2: 最適解（int[26] で個数を数える）

### 考え方

英小文字は26種類だけなので、`magazine` に各文字が何個あるかを `int[26]` に数えておきます。そのあと `ransomNote` の文字を1つ使うたびに、その文字のカウントを1減らします。**カウントがマイナスになったら、足りない** ということなので false です。

例3 `ransomNote = "aa", magazine = "aab"`:

1. `magazine` を数える: `a = 2, b = 1`
2. `ransomNote` の1文字目 `a`: `a = 1`
3. 2文字目 `a`: `a = 0`（マイナスではないので OK）
4. 最後まで読めたので true

```java
int[] count = new int[26];
for (int i = 0; i < magazine.length(); i++) {
    count[magazine.charAt(i) - 'a']++;
}
for (int i = 0; i < ransomNote.length(); i++) {
    int idx = ransomNote.charAt(i) - 'a';
    count[idx]--;
    if (count[idx] < 0) {
        return false;
    }
}
return true;
```

さらに、`ransomNote` の方が長ければ絶対に作れないので、最初に長さを比べて false を返しています。

### 計算量

- 時間: 2つの文字列を1回ずつ走査するので **O(r + m)**
- 空間: 配列の大きさは 26 で一定なので **O(1)**

## 計算量の比較

| 解法 | 時間 | 空間 | r = m = 10^5 のときの目安 |
| --- | --- | --- | --- |
| 愚直解（1文字ずつ探す） | O(r * m) | O(m) | 最悪 約 50億回の比較（時間切れ） |
| int[26] カウント | O(r + m) | O(1) | 約 20万回の配列操作 |

## Java のポイント・つまずきやすい点

- `c - 'a'` で英小文字を 0〜25 の添字に変換するのは、文字カウント問題の定番テクニックです。`int[26]` は `HashMap<Character, Integer>` と同じ役割ですが、ボクシング（`char` を `Character` に包む処理）がなく、ずっと速いです。
- 愚直解を `magazine = magazine.replaceFirst(...)` や `substring` で「使った文字を消す」形で書くこともできますが、String は不変なので、消すたびに **新しい String を丸ごと作る**（O(m)）ことになります。この問題では、印を付ける配列やカウント配列で管理する方が効率的です。
- `boolean` 配列の初期値は `false`、`int` 配列の初期値は `0` です。Java では配列を `new` すると自動でこれらの値で埋められるので、自分で初期化する必要はありません。
- 「減らしてからマイナスかを調べる」順番が大事です。先に `count[idx] == 0` を調べる書き方でもよいですが、どちらかに統一して混乱しないようにしましょう。
