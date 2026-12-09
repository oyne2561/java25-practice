# 412. Fizz Buzz

- 難易度: Easy
- トピック: Math, String, Simulation
- 元の問題: [https://leetcode.com/problems/fizz-buzz/](https://leetcode.com/problems/fizz-buzz/)
- 自分の解答を実行: `./run.sh 412`（`Solution.java`）
- 解答を実行: `./run.sh 412 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

整数 `n` が与えられます。次のルールで作った文字列の配列 `answer` を返してください。ただし `answer` は **1始まり**（`answer[1]` から `answer[n]` まで。Java のリストとしては 0 番目が `1` に対応する）で考えます。

- `i` が `3` でも `5` でも割り切れるなら、`answer[i] == "FizzBuzz"`
- `i` が `3` で割り切れるなら、`answer[i] == "Fizz"`
- `i` が `5` で割り切れるなら、`answer[i] == "Buzz"`
- 上のどれにも当てはまらなければ、`answer[i] == i`（`i` を文字列にしたもの）

**例1:**

- 入力: `n = 3`
- 出力: `["1","2","Fizz"]`

**例2:**

- 入力: `n = 5`
- 出力: `["1","2","Fizz","4","Buzz"]`

**例3:**

- 入力: `n = 15`
- 出力: `["1","2","Fizz","4","Buzz","Fizz","7","8","Fizz","Buzz","11","Fizz","13","14","FizzBuzz"]`

**制約:**

- `1 <= n <= 10^4`

## English (original)

Given an integer `n`, return *a string array* `answer`* (**1-indexed**) where*:

- `answer[i] == "FizzBuzz"` if `i` is divisible by `3` and `5`.
- `answer[i] == "Fizz"` if `i` is divisible by `3`.
- `answer[i] == "Buzz"` if `i` is divisible by `5`.
- `answer[i] == i` (as a string) if none of the above conditions are true.

**Example 1:**

```
Input: n = 3
Output: ["1","2","Fizz"]
```
**Example 2:**

```
Input: n = 5
Output: ["1","2","Fizz","4","Buzz"]
```
**Example 3:**

```
Input: n = 15
Output: ["1","2","Fizz","4","Buzz","Fizz","7","8","Fizz","Buzz","11","Fizz","13","14","FizzBuzz"]
```

**Constraints:**

- `1 <= n <= 10^4`
