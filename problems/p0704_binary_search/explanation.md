# 704. Binary Search 解説

コード: [Answer.java](Answer.java)（`./run.sh 704 a` で実行）

## 問題の言い換え

小さい順に並んだ配列から `target` を探し、あれば添字、なければ `-1` を返す問題です。名前のとおり **二分探索** の基本形で、`O(log n)` で解くことが求められています。

## 方針1: 愚直解（線形探索）

### 考え方

左から順に1つずつ `target` と比べます。

```java
for (int i = 0; i < nums.length; i++) {
    if (nums[i] == target) {
        return i;
    }
}
return -1;
```

### 計算量

- 時間: 最悪で全要素を見るので **O(n)**
- 空間: **O(1)**

### なぜ遅いのか

配列がソート済みであることを使っていません。ソート済みなら、真ん中の1つを見るだけで「`target` は左半分にしかありえない」または「右半分にしかありえない」がわかります。1回の比較で候補を半分に減らせるのに、線形探索は1回の比較で1つしか減らせません。

## 方針2: 最適解（二分探索）

### 考え方

探す範囲を `[left, right]`（両端を含む）として、`left = 0`, `right = n - 1` から始めます。範囲が空でない間（`left <= right`）、真ん中 `mid` と比べます。

- `nums[mid] == target` → 見つかったので `mid` を返す
- `nums[mid] < target` → `mid` 以下は全部 `target` より小さいので、`left = mid + 1`
- `nums[mid] > target` → `mid` 以上は全部 `target` より大きいので、`right = mid - 1`

範囲が空になったら（`left > right`）、`target` はないので `-1` を返します。

`nums = [-1,0,3,5,9,12], target = 9` の場合:

| left | right | mid | nums[mid] | 操作 |
| --- | --- | --- | --- | --- |
| 0 | 5 | 2 | 3 | 3 < 9 → `left = 3` |
| 3 | 5 | 4 | 9 | 見つかった → 4 を返す |

`target = 2` の場合:

| left | right | mid | nums[mid] | 操作 |
| --- | --- | --- | --- | --- |
| 0 | 5 | 2 | 3 | 3 > 2 → `right = 1` |
| 0 | 1 | 0 | -1 | -1 < 2 → `left = 1` |
| 1 | 1 | 1 | 0 | 0 < 2 → `left = 2` |
| 2 | 1 | - | - | `left > right` なので -1 を返す |

```java
int left = 0;
int right = nums.length - 1;
while (left <= right) {
    int mid = left + (right - left) / 2;
    if (nums[mid] == target) {
        return mid;
    } else if (nums[mid] < target) {
        left = mid + 1;
    } else {
        right = mid - 1;
    }
}
return -1;
```

### 計算量

- 時間: 1回ごとに範囲が半分になるので **O(log n)**
- 空間: **O(1)**

## 計算量の比較

| 解法 | 時間 | 空間 | n = 10^4 のときの目安 |
| --- | --- | --- | --- |
| 愚直解（線形探索） | O(n) | O(1) | 最大 約 1万回の比較 |
| 二分探索 | O(log n) | O(1) | 最大 約 14回の比較 |

## Java のポイント・つまずきやすい点

- 二分探索のバグの多くは **範囲の決め方の不一致** です。この書き方では「範囲は両端を含む `[left, right]`」と決めているので、`right = n - 1`、ループは `left <= right`、更新は `mid ± 1` で統一します。`left < right` にすると要素が1つ残ったときに調べずに終わってしまい、`right = mid` にすると無限ループになることがあります。
- `mid = (left + right) / 2` は、`left + right` が `int` の上限を超えるほど大きい配列でオーバーフローします。`left + (right - left) / 2` と書くのが安全です。
- Java には `Arrays.binarySearch(nums, target)` があります。見つかれば添字、見つからなければ `-1` とは限らない負の値（`-(挿入位置) - 1`）を返すので、`int i = Arrays.binarySearch(nums, target); return i >= 0 ? i : -1;` のように変換して使います。
- 35. Search Insert Position は「見つからなければ挿入位置を返す」二分探索の応用です。あわせて解いてみてください。
