# 121. Best Time to Buy and Sell Stock

- 難易度: Easy
- トピック: Array, Dynamic Programming
- 元の問題: [https://leetcode.com/problems/best-time-to-buy-and-sell-stock/](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/)
- 自分の解答を実行: `./run.sh 121`（`Solution.java`）
- 解答を実行: `./run.sh 121 a`（`Answer.java`）／ 解説: [explanation.md](explanation.md)

## 日本語訳

配列 `prices` が与えられます。`prices[i]` は、ある株の `i` 日目の価格です。

**ある1日** を選んで株を1株買い、**それより後の別の日** を選んでその株を売ることで、利益をできるだけ大きくしたいと考えています。

**この取引で得られる最大の利益** を返してください。利益を出せない場合は `0` を返してください。

**例1:**

- 入力: `prices = [7,1,5,3,6,4]`
- 出力: `5`
- 説明: 2日目（価格 = 1）に買って5日目（価格 = 6）に売ると、利益は 6 - 1 = 5 です。2日目に買って1日目に売ることはできません。売る前に買う必要があるからです。

**例2:**

- 入力: `prices = [7,6,4,3,1]`
- 出力: `0`
- 説明: この場合は取引をしないので、最大利益は 0 です。

**制約:**

- `1 <= prices.length <= 10^5`
- `0 <= prices[i] <= 10^4`

## English (original)

You are given an array `prices` where `prices[i]` is the price of a given stock on the `i^th` day.

You want to maximize your profit by choosing a **single day** to buy one stock and choosing a **different day in the future** to sell that stock.

Return *the maximum profit you can achieve from this transaction*. If you cannot achieve any profit, return `0`.

**Example 1:**

```
Input: prices = [7,1,5,3,6,4]
Output: 5
Explanation: Buy on day 2 (price = 1) and sell on day 5 (price = 6), profit = 6-1 = 5.
Note that buying on day 2 and selling on day 1 is not allowed because you must buy before you sell.
```

**Example 2:**

```
Input: prices = [7,6,4,3,1]
Output: 0
Explanation: In this case, no transactions are done and the max profit = 0.
```

**Constraints:**

- `1 <= prices.length <= 10^5`
- `0 <= prices[i] <= 10^4`
