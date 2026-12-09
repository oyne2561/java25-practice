package problems.p0021_merge_two_sorted_lists;

import java.util.*;

import common.ListNode;

/**
 * 21. Merge Two Sorted Lists の解答
 * 解説: problems/p0021_merge_two_sorted_lists/explanation.md（./run.sh 21 e）
 * 実行: ./run.sh 21 a
 */
public class Answer {

    /**
     * 愚直解: 全ノードの値を ArrayList に集めてソートし、新しいリストを作り直す。
     * 時間 O((m+n) log(m+n)) / 空間 O(m+n)
     */
    public ListNode bruteForce(ListNode list1, ListNode list2) {
        List<Integer> values = new ArrayList<>();
        for (ListNode cur = list1; cur != null; cur = cur.next) {
            values.add(cur.val);
        }
        for (ListNode cur = list2; cur != null; cur = cur.next) {
            values.add(cur.val);
        }
        Collections.sort(values);

        ListNode dummy = new ListNode();
        ListNode tail = dummy;
        for (int v : values) {
            tail.next = new ListNode(v);
            tail = tail.next;
        }
        return dummy.next;
    }

    /**
     * 最適解（反復）: ダミーノードの後ろに、2つの先頭のうち小さい方を順につないでいく。
     * 時間 O(m+n) / 空間 O(1)
     */
    public ListNode optimal(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode();
        ListNode tail = dummy;
        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                tail.next = list1;
                list1 = list1.next;
            } else {
                tail.next = list2;
                list2 = list2.next;
            }
            tail = tail.next;
        }
        // 片方が尽きたら、残りはすでにソート済みなので丸ごとつなぐ
        tail.next = (list1 != null) ? list1 : list2;
        return dummy.next;
    }

    /**
     * 別解（再帰）: 小さい方の先頭を選び、その next に「残りをマージした結果」をつなぐ。
     * 時間 O(m+n) / 空間 O(m+n)（再帰の呼び出しスタック）
     */
    public ListNode recursive(ListNode list1, ListNode list2) {
        if (list1 == null) {
            return list2;
        }
        if (list2 == null) {
            return list1;
        }
        if (list1.val <= list2.val) {
            list1.next = recursive(list1.next, list2);
            return list1;
        } else {
            list2.next = recursive(list1, list2.next);
            return list2;
        }
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解） ---");
        System.out.println(ListNode.toString(a.bruteForce(ListNode.of(1, 2, 4), ListNode.of(1, 3, 4)))); // 期待値: 1 -> 1 -> 2 -> 3 -> 4 -> 4
        System.out.println(ListNode.toString(a.bruteForce(ListNode.of(), ListNode.of())));               // 期待値: []
        System.out.println(ListNode.toString(a.bruteForce(ListNode.of(), ListNode.of(0))));              // 期待値: 0

        System.out.println("--- optimal（最適解: 反復） ---");
        System.out.println(ListNode.toString(a.optimal(ListNode.of(1, 2, 4), ListNode.of(1, 3, 4)))); // 期待値: 1 -> 1 -> 2 -> 3 -> 4 -> 4
        System.out.println(ListNode.toString(a.optimal(ListNode.of(), ListNode.of())));               // 期待値: []
        System.out.println(ListNode.toString(a.optimal(ListNode.of(), ListNode.of(0))));              // 期待値: 0

        System.out.println("--- recursive（別解: 再帰） ---");
        System.out.println(ListNode.toString(a.recursive(ListNode.of(1, 2, 4), ListNode.of(1, 3, 4)))); // 期待値: 1 -> 1 -> 2 -> 3 -> 4 -> 4
        System.out.println(ListNode.toString(a.recursive(ListNode.of(), ListNode.of())));               // 期待値: []
        System.out.println(ListNode.toString(a.recursive(ListNode.of(), ListNode.of(0))));              // 期待値: 0
    }
}
