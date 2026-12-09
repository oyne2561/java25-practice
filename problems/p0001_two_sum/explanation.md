# 1. Two Sum 解説

コード: [Answer.java](Answer.java)（`./run.sh 1 a` で実行）

## 問題の言い換え

配列の中から「足して `target` になる2つ」を探し、その **値ではなく添字** を返す問題です。答えは必ず1組だけあります。

## 方針1: 愚直解（全ペアを試す）

### 考え方

すべての組み合わせ `(i, j)`（`i < j`）について `nums[i] + nums[j] == target` かどうかを調べます。`j` を `i + 1` から始めると、同じ要素を2回使うことも、同じペアを2回調べることも防げます。

```java
for (int i = 0; i < nums.length; i++) {
    for (int j = i + 1; j < nums.length; j++) {
        if (nums[i] + nums[j] == target) {
            return new int[]{i, j};
        }
    }
}
```

### 計算量

- 時間: ペアの数は `n(n-1)/2` なので **O(n^2)**
- 空間: 追加の配列などを使わないので **O(1)**

### なぜ遅いのか

`i` を固定したとき、「`target - nums[i]` がどこかにあるか」を毎回配列全体から探し直しています。この **探す部分が O(n)** なので、全体で O(n) × O(n) になります。

## 方針2: 最適解（HashMap で1回だけ走査）

### 考え方

「相方 `target - nums[i]` を探す」部分を速くすれば全体が速くなります。HashMap を使うと、値が存在するかどうかを **平均 O(1)** で調べられます。

左から順に見ていき、各 `nums[i]` について:

1. 相方 `need = target - nums[i]` が、すでに見た値の中（HashMap）にあるか調べる
2. あれば `[相方の添字, i]` を返して終わり
3. なければ `nums[i] → i` を HashMap に登録して次へ進む

**先に調べてから登録する** のがポイントです。順番を逆にして先に登録すると、`nums = [3, 2, 4], target = 6` で `i = 0` のときに `3` が自分自身を相方として見つけてしまい、間違った答え `[0, 0]` を返します。

```java
Map<Integer, Integer> seen = new HashMap<>();
for (int i = 0; i < nums.length; i++) {
    int need = target - nums[i];
    Integer j = seen.get(need);
    if (j != null) {
        return new int[]{j, i};
    }
    seen.put(nums[i], i);
}
```

### 計算量

- 時間: 配列を1回走査し、HashMap の操作は平均 O(1) なので **O(n)**
- 空間: HashMap に最大 n 個登録するので **O(n)**

## 計算量の比較

| 解法 | 時間 | 空間 | n = 10^4 のときの目安 |
| --- | --- | --- | --- |
| 愚直解（全ペア） | O(n^2) | O(1) | 約 5,000万回の比較 |
| HashMap 1パス | O(n) | O(n) | 約 1万回の HashMap 操作 |

**メモリを O(n) 使う代わりに、時間を O(n^2) から O(n) に減らしています。** このように「メモリと時間を交換する」のはよく使う考え方です。

別解として「ソートして両端から2つのポインタを寄せていく」方法もあり、時間 O(n log n) です。ただしソートすると元の添字がわからなくなるので、この問題では `(値, 元の添字)` のペアをソートする必要があり、HashMap より手間がかかります。

## Java のポイント・つまずきやすい点

- `seen.get(need)` は見つからないと `null` を返します。`int j = seen.get(need);` と書くと、null を int に変換しようとして `NullPointerException` になります。`Integer` で受けるか、`containsKey` で先に確認しましょう。
- `HashMap<Integer, Integer>` は `int` を `Integer` に包む処理（オートボクシング）が入るため、O(1) でも配列よりは遅いです。この問題の規模では気にしなくて大丈夫です。
- `nums[i] + nums[j]` の最大値は `2 * 10^9` で、`int` の上限（約 `2.1 * 10^9`）にぎりぎり収まります。`target - nums[i]` も範囲内です。
