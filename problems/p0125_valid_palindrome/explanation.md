# 125. Valid Palindrome 解説

コード: [Answer.java](Answer.java)（`./run.sh 125 a` で実行）

## 問題の言い換え

**英数字だけを見て、大文字・小文字を区別せずに** 回文（前から読んでも後ろから読んでも同じ）かどうかを判定する問題です。空白・記号（`,` や `:`）は無視します。

どちらの解法も時間は O(n) なので、**素直な解法と、追加メモリを使わない解法** を比べます。

## 方針1: 素直な解法（整形してから反転と比べる）

### 考え方

問題文の定義をそのままコードにします。

1. 英数字だけを取り出し、小文字にして新しい文字列 `cleaned` を作る
2. それを反転した文字列 `reversed` を作る
3. `cleaned.equals(reversed)` なら回文

```java
StringBuilder sb = new StringBuilder();
for (char c : s.toCharArray()) {
    if (Character.isLetterOrDigit(c)) {
        sb.append(Character.toLowerCase(c));
    }
}
String cleaned = sb.toString();
String reversed = sb.reverse().toString();
return cleaned.equals(reversed);
```

### 計算量

- 時間: 整形・反転・比較がそれぞれ O(n) なので **O(n)**
- 空間: 整形した文字列と反転した文字列を作るので **O(n)**

### この解法の弱点

速さは十分ですが、元の文字列とほぼ同じ大きさの文字列を **2つも新しく作って** います。また、`"race a car"` のように先頭と末尾がすぐ食い違う場合でも、全体を整形し終わるまで判定できません。

## 方針2: 工夫した解法（両端から2ポインタ）

### 考え方

回文かどうかは「先頭と末尾」「2番目と最後から2番目」…を比べればわかります。そこで、左端を指す `left` と右端を指す `right` を用意して、内側へ寄せていきます。新しい文字列は作らず、元の文字列をその場で見ます。

1. `left` が英数字を指すまで右へ進める（記号・空白を飛ばす）
2. `right` が英数字を指すまで左へ進める
3. 2つの文字を小文字にして比べ、違えば false
4. 同じなら `left++`, `right--` して繰り返す
5. `left >= right` になったら（すれ違ったら）true

```java
int left = 0;
int right = s.length() - 1;
while (left < right) {
    while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
        left++;
    }
    while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
        right--;
    }
    if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
        return false;
    }
    left++;
    right--;
}
return true;
```

例3 `" "` は `left = right = 0` なので、ループに入らずそのまま true です。

### 計算量

- 時間: `left` と `right` は合わせて最大 n 歩しか進まないので **O(n)**
- 空間: ポインタ2つだけなので **O(1)**

## 計算量の比較

| 解法 | 時間 | 空間 | n = 2 * 10^5 のときの目安 |
| --- | --- | --- | --- |
| 整形して反転と比較 | O(n) | O(n) | 約 60万回の文字操作 + 最大 40万文字分の新しい文字列 |
| 両端から2ポインタ | O(n) | O(1) | 最大 約 20万回の文字チェック、追加メモリなし |

## Java のポイント・つまずきやすい点

- `Character.isLetterOrDigit(c)` は英字または数字なら true、`Character.toLowerCase(c)` は小文字に変換します。自分で `'a' <= c && c <= 'z'` のように書いてもかまいませんが、大文字・小文字・数字の3パターンを書き忘れやすいです。
- 文字列を1文字ずつ組み立てるときに `cleaned += c` と書くと、String は不変なので **毎回文字列全体をコピーした新しい String** が作られ、全体で O(n^2) になります。`StringBuilder` の `append` を使えば O(n) です。
- `sb.reverse()` は **sb 自身を書き換えて** から sb を返します。そのため、上のコードでは反転する前に `sb.toString()` で `cleaned` を取り出しておく必要があります。順番を逆にすると、両方とも反転後の文字列になって常に true になってしまいます。
- `char` 同士は `!=` で比較して大丈夫です（`char` は基本型）。`String` 同士の比較は `equals` を使います。
- 内側の `while` にも `left < right` を入れないと、記号だけの文字列（例: `".,"`）でポインタが文字列の外に出てしまいます。
