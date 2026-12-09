# LeetCode Easy 50問 × Java 25 練習環境

LeetCode の定番 Easy 問題50問を、日本語訳・英語原文・元の問題へのリンク・自分で解く雛形・解答（愚直解と最適解）・計算量の解説付きでまとめた練習環境です。コンパイル不要で、`./run.sh 1` のように番号を指定するだけで実行できます。

## セットアップ

### Java 25 への切り替え（sdkman）

このディレクトリには `.sdkmanrc`（`java=25.0.5.1+2-tem`）を置いています。sdkman の自動切り替え（`~/.sdkman/etc/config` の `sdkman_auto_env=true`）が有効なので、**このディレクトリに `cd` するか、ここでターミナルを開くと自動で Java 25 に切り替わります**。ディレクトリから出ると元のバージョンに戻ります。

```bash
cd ~/pra/java
java -version        # openjdk version "25..." と表示されれば OK
```

切り替わらないときは、次のどちらかを実行してください。

```bash
sdk env              # .sdkmanrc を読み込んでこのシェルを Java 25 にする
sdk env install      # Java 25 が未インストールならインストールする
```

`run.sh` は、今の `java` が古い場合でも `~/.sdkman/candidates/java/25.0.5.1+2-tem` を探して使うので、切り替え前でも動きます。

## コマンド

| コマンド | 内容 |
| --- | --- |
| `./run.sh 1` | 問題1の **自分の解答**（`Solution.java`）を実行 |
| `./run.sh 1 a` | 問題1の **解答**（`Answer.java`）を実行（`answer` でも可） |
| `./run.sh 1 s` | 問題1の **問題文**（`README.md`）をターミナルに表示（`show` でも可） |
| `./run.sh 1 e` | 問題1の **解説**（`explanation.md`）をターミナルに表示（`explain` でも可） |
| `./run.sh play` | 自由練習用の `playground/Playground.java` を実行 |
| `./run.sh list` | 問題一覧を表示 |
| `./run.sh all` | すべての `Answer.java` を順に実行 |
| `./run.sh path/to/Foo.java` | 任意の Java ファイルを実行 |

`run.sh` を使わずに直接実行することもできます（ルートディレクトリで実行してください）。

```bash
java problems/p0001_two_sum/Solution.java
java playground/Playground.java
```

Java 22 以降の「複数ファイルのソースコードをそのまま実行する機能」を使っているので、`javac` でのコンパイルは不要です。`common/` の `ListNode` や `TreeNode` も自動で読み込まれます。

## 学習の進め方

1. `./run.sh 1 s` か `problems/p0001_two_sum/README.md` で問題文を読む（日本語訳が先、英語原文は後ろにあります）
2. `problems/p0001_two_sum/Solution.java` の `// TODO` に解答を書く
3. `./run.sh 1` で実行し、表示された結果を行末の `// 期待値: ...` コメントと見比べる
4. 解けたら（または詰まったら）`explanation.md` で解説を読み、`./run.sh 1 a` で愚直解と最適解の結果を確認する
5. 余力があれば LeetCode の元の問題ページで提出してみる（`Solution` クラスの中身をそのまま貼り付けられます）

ヒント:

- 判定の仕組みは入れていません。結果は `println` で表示されるので、コメントの期待値と目で比べてください。自分で入力を足して試すのも自由です。
- `Solution.java` を最初の状態に戻したいときは `git checkout problems/p0001_two_sum/Solution.java` で戻せます。
- 思いついたコードを試したいときは `playground/Playground.java` を自由に書き換えてください。

## ディレクトリ構成

```
.
├── README.md                 このファイル
├── .sdkmanrc                 Java 25 の自動切り替え設定
├── run.sh                    実行スクリプト
├── playground/
│   └── Playground.java       自由練習用
├── common/
│   ├── ListNode.java         連結リスト（ListNode.of(1, 2, 3) で作れる、表示は 1 -> 2 -> 3）
│   └── TreeNode.java         二分木（TreeNode.of(3, 9, 20, null, null, 15, 7) で作れる）
└── problems/
    └── p0001_two_sum/
        ├── README.md         問題文（日本語訳・英語原文・元リンク）
        ├── Solution.java     自分で解く雛形
        ├── Answer.java       解答（愚直解と最適解）
        └── explanation.md    解説（考え方・計算量の比較・Java の注意点）
```

## 問題一覧（おすすめの解く順）

上から順に解くと、基本の考え方を少しずつ積み上げられます。解いたら `[ ]` を `[x]` に書き換えて進捗管理に使ってください。

### 1. 配列・ハッシュ（15問）

配列の走査、2つのポインタ、HashMap/HashSet、二分探索の基本です。

- [ ] [1. Two Sum](problems/p0001_two_sum/)（足して target になる2つの数）・[LeetCode](https://leetcode.com/problems/two-sum/)・[解説](problems/p0001_two_sum/explanation.md)
- [ ] [217. Contains Duplicate](problems/p0217_contains_duplicate/)（重複があるか）・[LeetCode](https://leetcode.com/problems/contains-duplicate/)・[解説](problems/p0217_contains_duplicate/explanation.md)
- [ ] [27. Remove Element](problems/p0027_remove_element/)（指定した値を取り除く）・[LeetCode](https://leetcode.com/problems/remove-element/)・[解説](problems/p0027_remove_element/explanation.md)
- [ ] [26. Remove Duplicates from Sorted Array](problems/p0026_remove_duplicates_from_sorted_array/)（ソート済み配列の重複を取り除く）・[LeetCode](https://leetcode.com/problems/remove-duplicates-from-sorted-array/)・[解説](problems/p0026_remove_duplicates_from_sorted_array/explanation.md)
- [ ] [283. Move Zeroes](problems/p0283_move_zeroes/)（0 を末尾に移動）・[LeetCode](https://leetcode.com/problems/move-zeroes/)・[解説](problems/p0283_move_zeroes/explanation.md)
- [ ] [66. Plus One](problems/p0066_plus_one/)（桁の配列に 1 を足す）・[LeetCode](https://leetcode.com/problems/plus-one/)・[解説](problems/p0066_plus_one/explanation.md)
- [ ] [88. Merge Sorted Array](problems/p0088_merge_sorted_array/)（ソート済み配列のマージ）・[LeetCode](https://leetcode.com/problems/merge-sorted-array/)・[解説](problems/p0088_merge_sorted_array/explanation.md)
- [ ] [121. Best Time to Buy and Sell Stock](problems/p0121_best_time_to_buy_and_sell_stock/)（株の最大利益）・[LeetCode](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/)・[解説](problems/p0121_best_time_to_buy_and_sell_stock/explanation.md)
- [ ] [118. Pascal's Triangle](problems/p0118_pascals_triangle/)（パスカルの三角形）・[LeetCode](https://leetcode.com/problems/pascals-triangle/)・[解説](problems/p0118_pascals_triangle/explanation.md)
- [ ] [169. Majority Element](problems/p0169_majority_element/)（過半数を占める要素）・[LeetCode](https://leetcode.com/problems/majority-element/)・[解説](problems/p0169_majority_element/explanation.md)
- [ ] [136. Single Number](problems/p0136_single_number/)（1回だけ現れる数）・[LeetCode](https://leetcode.com/problems/single-number/)・[解説](problems/p0136_single_number/explanation.md)
- [ ] [268. Missing Number](problems/p0268_missing_number/)（欠けている数）・[LeetCode](https://leetcode.com/problems/missing-number/)・[解説](problems/p0268_missing_number/explanation.md)
- [ ] [350. Intersection of Two Arrays II](problems/p0350_intersection_of_two_arrays_ii/)（2つの配列の共通部分）・[LeetCode](https://leetcode.com/problems/intersection-of-two-arrays-ii/)・[解説](problems/p0350_intersection_of_two_arrays_ii/explanation.md)
- [ ] [704. Binary Search](problems/p0704_binary_search/)（二分探索）・[LeetCode](https://leetcode.com/problems/binary-search/)・[解説](problems/p0704_binary_search/explanation.md)
- [ ] [35. Search Insert Position](problems/p0035_search_insert_position/)（挿入する位置を二分探索）・[LeetCode](https://leetcode.com/problems/search-insert-position/)・[解説](problems/p0035_search_insert_position/explanation.md)

### 2. 文字列（12問）

文字の数え上げ、`StringBuilder`、スタック、2つのポインタです。

- [ ] [412. Fizz Buzz](problems/p0412_fizz_buzz/)（Fizz Buzz）・[LeetCode](https://leetcode.com/problems/fizz-buzz/)・[解説](problems/p0412_fizz_buzz/explanation.md)
- [ ] [344. Reverse String](problems/p0344_reverse_string/)（文字列をその場で反転）・[LeetCode](https://leetcode.com/problems/reverse-string/)・[解説](problems/p0344_reverse_string/explanation.md)
- [ ] [58. Length of Last Word](problems/p0058_length_of_last_word/)（最後の単語の長さ）・[LeetCode](https://leetcode.com/problems/length-of-last-word/)・[解説](problems/p0058_length_of_last_word/explanation.md)
- [ ] [242. Valid Anagram](problems/p0242_valid_anagram/)（アナグラムか判定）・[LeetCode](https://leetcode.com/problems/valid-anagram/)・[解説](problems/p0242_valid_anagram/explanation.md)
- [ ] [383. Ransom Note](problems/p0383_ransom_note/)（雑誌の文字で手紙が作れるか）・[LeetCode](https://leetcode.com/problems/ransom-note/)・[解説](problems/p0383_ransom_note/explanation.md)
- [ ] [387. First Unique Character in a String](problems/p0387_first_unique_character_in_a_string/)（最初の重複しない文字）・[LeetCode](https://leetcode.com/problems/first-unique-character-in-a-string/)・[解説](problems/p0387_first_unique_character_in_a_string/explanation.md)
- [ ] [125. Valid Palindrome](problems/p0125_valid_palindrome/)（回文か判定）・[LeetCode](https://leetcode.com/problems/valid-palindrome/)・[解説](problems/p0125_valid_palindrome/explanation.md)
- [ ] [14. Longest Common Prefix](problems/p0014_longest_common_prefix/)（最長の共通の先頭部分）・[LeetCode](https://leetcode.com/problems/longest-common-prefix/)・[解説](problems/p0014_longest_common_prefix/explanation.md)
- [ ] [13. Roman to Integer](problems/p0013_roman_to_integer/)（ローマ数字を整数に）・[LeetCode](https://leetcode.com/problems/roman-to-integer/)・[解説](problems/p0013_roman_to_integer/explanation.md)
- [ ] [205. Isomorphic Strings](problems/p0205_isomorphic_strings/)（文字の対応が一対一か）・[LeetCode](https://leetcode.com/problems/isomorphic-strings/)・[解説](problems/p0205_isomorphic_strings/explanation.md)
- [ ] [20. Valid Parentheses](problems/p0020_valid_parentheses/)（括弧の対応が正しいか）・[LeetCode](https://leetcode.com/problems/valid-parentheses/)・[解説](problems/p0020_valid_parentheses/explanation.md)
- [ ] [28. Find the Index of the First Occurrence in a String](problems/p0028_find_the_index_of_the_first_occurrence_in_a_string/)（部分文字列が最初に現れる位置）・[LeetCode](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/)・[解説](problems/p0028_find_the_index_of_the_first_occurrence_in_a_string/explanation.md)

### 3. 数学・ビット演算（5問）

桁の操作、オーバーフロー、ビット演算、循環の検出です。

- [ ] [9. Palindrome Number](problems/p0009_palindrome_number/)（回文になる数か）・[LeetCode](https://leetcode.com/problems/palindrome-number/)・[解説](problems/p0009_palindrome_number/explanation.md)
- [ ] [171. Excel Sheet Column Number](problems/p0171_excel_sheet_column_number/)（Excel の列名を番号に）・[LeetCode](https://leetcode.com/problems/excel-sheet-column-number/)・[解説](problems/p0171_excel_sheet_column_number/explanation.md)
- [ ] [191. Number of 1 Bits](problems/p0191_number_of_1_bits/)（2進数の 1 の個数）・[LeetCode](https://leetcode.com/problems/number-of-1-bits/)・[解説](problems/p0191_number_of_1_bits/explanation.md)
- [ ] [69. Sqrt(x)](problems/p0069_sqrtx/)（平方根の整数部分）・[LeetCode](https://leetcode.com/problems/sqrtx/)・[解説](problems/p0069_sqrtx/explanation.md)
- [ ] [202. Happy Number](problems/p0202_happy_number/)（ハッピー数か）・[LeetCode](https://leetcode.com/problems/happy-number/)・[解説](problems/p0202_happy_number/explanation.md)

### 4. 連結リスト（7問）

ポインタのつなぎ替え、ダミーノード、速いポインタと遅いポインタです。

- [ ] [206. Reverse Linked List](problems/p0206_reverse_linked_list/)（リストの反転）・[LeetCode](https://leetcode.com/problems/reverse-linked-list/)・[解説](problems/p0206_reverse_linked_list/explanation.md)
- [ ] [83. Remove Duplicates from Sorted List](problems/p0083_remove_duplicates_from_sorted_list/)（ソート済みリストの重複を取り除く）・[LeetCode](https://leetcode.com/problems/remove-duplicates-from-sorted-list/)・[解説](problems/p0083_remove_duplicates_from_sorted_list/explanation.md)
- [ ] [203. Remove Linked List Elements](problems/p0203_remove_linked_list_elements/)（指定した値のノードを取り除く）・[LeetCode](https://leetcode.com/problems/remove-linked-list-elements/)・[解説](problems/p0203_remove_linked_list_elements/explanation.md)
- [ ] [21. Merge Two Sorted Lists](problems/p0021_merge_two_sorted_lists/)（ソート済みリストのマージ）・[LeetCode](https://leetcode.com/problems/merge-two-sorted-lists/)・[解説](problems/p0021_merge_two_sorted_lists/explanation.md)
- [ ] [141. Linked List Cycle](problems/p0141_linked_list_cycle/)（リストに循環があるか）・[LeetCode](https://leetcode.com/problems/linked-list-cycle/)・[解説](problems/p0141_linked_list_cycle/explanation.md)
- [ ] [234. Palindrome Linked List](problems/p0234_palindrome_linked_list/)（回文のリストか）・[LeetCode](https://leetcode.com/problems/palindrome-linked-list/)・[解説](problems/p0234_palindrome_linked_list/explanation.md)
- [ ] [160. Intersection of Two Linked Lists](problems/p0160_intersection_of_two_linked_lists/)（2つのリストが合流するノード）・[LeetCode](https://leetcode.com/problems/intersection-of-two-linked-lists/)・[解説](problems/p0160_intersection_of_two_linked_lists/explanation.md)

### 5. 二分木（10問）

再帰（DFS）、幅優先探索（BFS）、木の高さの扱いです。

- [ ] [104. Maximum Depth of Binary Tree](problems/p0104_maximum_depth_of_binary_tree/)（木の最大の深さ）・[LeetCode](https://leetcode.com/problems/maximum-depth-of-binary-tree/)・[解説](problems/p0104_maximum_depth_of_binary_tree/explanation.md)
- [ ] [100. Same Tree](problems/p0100_same_tree/)（2つの木が同じか）・[LeetCode](https://leetcode.com/problems/same-tree/)・[解説](problems/p0100_same_tree/explanation.md)
- [ ] [226. Invert Binary Tree](problems/p0226_invert_binary_tree/)（木を左右反転）・[LeetCode](https://leetcode.com/problems/invert-binary-tree/)・[解説](problems/p0226_invert_binary_tree/explanation.md)
- [ ] [94. Binary Tree Inorder Traversal](problems/p0094_binary_tree_inorder_traversal/)（中間順の走査）・[LeetCode](https://leetcode.com/problems/binary-tree-inorder-traversal/)・[解説](problems/p0094_binary_tree_inorder_traversal/explanation.md)
- [ ] [101. Symmetric Tree](problems/p0101_symmetric_tree/)（左右対称な木か）・[LeetCode](https://leetcode.com/problems/symmetric-tree/)・[解説](problems/p0101_symmetric_tree/explanation.md)
- [ ] [112. Path Sum](problems/p0112_path_sum/)（根から葉までの合計が target になる道があるか）・[LeetCode](https://leetcode.com/problems/path-sum/)・[解説](problems/p0112_path_sum/explanation.md)
- [ ] [111. Minimum Depth of Binary Tree](problems/p0111_minimum_depth_of_binary_tree/)（木の最小の深さ）・[LeetCode](https://leetcode.com/problems/minimum-depth-of-binary-tree/)・[解説](problems/p0111_minimum_depth_of_binary_tree/explanation.md)
- [ ] [108. Convert Sorted Array to Binary Search Tree](problems/p0108_convert_sorted_array_to_binary_search_tree/)（ソート済み配列から二分探索木を作る）・[LeetCode](https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/)・[解説](problems/p0108_convert_sorted_array_to_binary_search_tree/explanation.md)
- [ ] [110. Balanced Binary Tree](problems/p0110_balanced_binary_tree/)（高さのバランスが取れているか）・[LeetCode](https://leetcode.com/problems/balanced-binary-tree/)・[解説](problems/p0110_balanced_binary_tree/explanation.md)
- [ ] [543. Diameter of Binary Tree](problems/p0543_diameter_of_binary_tree/)（木の直径）・[LeetCode](https://leetcode.com/problems/diameter-of-binary-tree/)・[解説](problems/p0543_diameter_of_binary_tree/explanation.md)

### 6. 動的計画法（1問）

- [ ] [70. Climbing Stairs](problems/p0070_climbing_stairs/)（階段の上り方の数）・[LeetCode](https://leetcode.com/problems/climbing-stairs/)・[解説](problems/p0070_climbing_stairs/explanation.md)

## 計算量の目安

解説では「制約の上限のときに何回くらい計算するか」も書いています。Java ではおおよそ **1秒に 10^8 回程度** の単純な計算ができる、と考えると見積もりやすいです。

| 計算量 | n = 10^4 | n = 10^5 | 名前・例 |
| --- | --- | --- | --- |
| O(1) | 1 | 1 | 定数時間（配列の添字アクセス、HashMap の検索） |
| O(log n) | 約 14 | 約 17 | 二分探索 |
| O(n) | 10^4 | 10^5 | 1回の走査 |
| O(n log n) | 約 1.3 × 10^5 | 約 1.7 × 10^6 | ソート |
| O(n^2) | 10^8 | 10^10（遅すぎる） | 二重ループ |

## 備考

- 問題文の英語原文は LeetCode から取得したものです（2026年12月時点）。最新の内容は各問題の LeetCode ページで確認してください。
- 当初候補だった 67. Add Binary は現在 LeetCode で Medium に変わっているため、代わりに 383. Ransom Note を収録しています。
