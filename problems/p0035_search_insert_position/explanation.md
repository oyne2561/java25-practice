# 35. Search Insert Position 解説

コード: [Answer.java](Answer.java)（`./run.sh 35 a` で実行）

## 問題の言い換え

ソート済み配列で **`target` 以上になる最初の位置** を求める問題です。

- `target` があれば、その位置が「`target` 以上になる最初の位置」です。
- なければ、`target` より大きい最初の要素の位置に挿入すればよく、これも「`target` 以上になる最初の位置」です。
- 全部 `target` より小さければ、答えは末尾の `nums.length` です。

つまり「ある場合」と「ない場合」を分けずに、1つの問いにまとめられます。

## 方針1: 愚直解（左から順に探す）

### 考え方

左から順に見て、初めて `nums[i] >= target` になった `i` を返します。最後まで見つからなければ `nums.length` を返します。

```java
for (int i = 0; i < nums.length; i++) {
    if (nums[i] >= target) {
        return i;
    }
}
return nums.length;
```

### 計算量

- 時間: 最悪で全要素を見るので **O(n)**
- 空間: **O(1)**

### なぜ遅いのか

ソート済みであることを「止めどころがわかる」程度にしか使っていません。ソート済みなら、真ん中の1つを見るだけで「答えは左半分にある／右半分にある」がわかり、一度に半分を捨てられます。問題文でも `O(log n)` が求められているので、この解法は条件を満たしません。

## 方針2: 最適解（二分探索）

### 考え方

答えの候補の範囲を `[left, right]` として、`left = 0`, `right = nums.length` から始めます（答えは末尾 `n` のこともあるので `right` は `n - 1` ではなく `n`）。

真ん中 `mid` を見て:

- `nums[mid] < target` なら、`mid` 以前はすべて `target` より小さいので答えではない → `left = mid + 1`
- `nums[mid] >= target` なら、`mid` は答えの候補（もっと左にあるかもしれない） → `right = mid`

`left == right` になったら範囲が1点に絞れたので、それが答えです。

`nums = [1,3,5,6], target = 2` の場合:

| left | right | mid | nums[mid] | 操作 |
| --- | --- | --- | --- | --- |
| 0 | 4 | 2 | 5 | 5 >= 2 → `right = 2` |
| 0 | 2 | 1 | 3 | 3 >= 2 → `right = 1` |
| 0 | 1 | 0 | 1 | 1 < 2 → `left = 1` |
| 1 | 1 | - | - | 終了。答えは 1 |

```java
int left = 0;
int right = nums.length;
while (left < right) {
    int mid = left + (right - left) / 2;
    if (nums[mid] < target) {
        left = mid + 1;
    } else {
        right = mid;
    }
}
return left;
```

### 計算量

- 時間: 1回ごとに範囲が半分になるので **O(log n)**
- 空間: **O(1)**

## 計算量の比較

| 解法 | 時間 | 空間 | n = 10^4 のときの目安 |
| --- | --- | --- | --- |
| 愚直解（線形探索） | O(n) | O(1) | 最大 約 1万回の比較 |
| 二分探索 | O(log n) | O(1) | 約 14回の比較 |

n が 100万になっても、二分探索なら約 20回で済みます。

## Java のポイント・つまずきやすい点

- `mid = (left + right) / 2` は `left + right` が `int` の上限を超えるとオーバーフローします。この問題の n では起きませんが、`left + (right - left) / 2` と書く習慣をつけておくと安全です。
- 二分探索は「`right` を `n` にするか `n - 1` にするか」「ループ条件は `<` か `<=` か」「`right = mid` か `mid - 1` か」の組み合わせを間違えやすいです。ここでは **「答えは必ず `left` 以上 `right` 以下にある」と決めて、`left < right` の間ループし、候補を残すときは `right = mid`** という形にしています。704. Binary Search の書き方（`left <= right`）と比べてみてください。
- Java には `Arrays.binarySearch(nums, target)` があり、見つからないときは `-(挿入位置) - 1` を返します。なので `int i = Arrays.binarySearch(nums, target); return i >= 0 ? i : -i - 1;` でも解けます。
