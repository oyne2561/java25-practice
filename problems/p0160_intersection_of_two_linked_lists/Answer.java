package problems.p0160_intersection_of_two_linked_lists;

import java.util.*;

import common.ListNode;

/**
 * 160. Intersection of Two Linked Lists の解答
 * 解説: problems/p0160_intersection_of_two_linked_lists/explanation.md（./run.sh 160 e）
 * 実行: ./run.sh 160 a
 */
public class Answer {

    /**
     * 愚直解: A の各ノードについて、B の全ノードと「同じノードか」を比べる。
     * 時間 O(m * n) / 空間 O(1)
     */
    public ListNode bruteForce(ListNode headA, ListNode headB) {
        for (ListNode a = headA; a != null; a = a.next) {
            for (ListNode b = headB; b != null; b = b.next) {
                if (a == b) {
                    return a;
                }
            }
        }
        return null;
    }

    /**
     * HashSet: A の全ノードを HashSet に入れ、B を先頭からたどって最初に見つかったノードを返す。
     * 時間 O(m + n) / 空間 O(m)
     */
    public ListNode hashSet(ListNode headA, ListNode headB) {
        Set<ListNode> nodesA = new HashSet<>();
        for (ListNode a = headA; a != null; a = a.next) {
            nodesA.add(a);
        }
        for (ListNode b = headB; b != null; b = b.next) {
            if (nodesA.contains(b)) {
                return b;
            }
        }
        return null;
    }

    /**
     * 最適解（2ポインタ）: 末尾に着いたら相手のリストの先頭へ移る。両者とも m + n 歩で交差点（なければ null）に同時に着く。
     * 時間 O(m + n) / 空間 O(1)
     */
    public ListNode optimal(ListNode headA, ListNode headB) {
        ListNode a = headA;
        ListNode b = headB;
        while (a != b) {
            a = (a == null) ? headB : a.next;
            b = (b == null) ? headA : b.next;
        }
        return a; // 交差ノード、または両方 null（交差なし）
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        ListNode[] ex1 = buildIntersected(8, new int[]{4, 1, 8, 4, 5}, new int[]{5, 6, 1, 8, 4, 5}, 2, 3);
        ListNode[] ex2 = buildIntersected(2, new int[]{1, 9, 1, 2, 4}, new int[]{3, 2, 4}, 3, 1);
        ListNode[] ex3 = buildIntersected(0, new int[]{2, 6, 4}, new int[]{1, 5}, 3, 2);

        System.out.println("--- bruteForce（愚直解） ---");
        System.out.println(valueOf(a.bruteForce(ex1[0], ex1[1]))); // 期待値: 8
        System.out.println(valueOf(a.bruteForce(ex2[0], ex2[1]))); // 期待値: 2
        System.out.println(valueOf(a.bruteForce(ex3[0], ex3[1]))); // 期待値: null

        System.out.println("--- hashSet（HashSet） ---");
        System.out.println(valueOf(a.hashSet(ex1[0], ex1[1]))); // 期待値: 8
        System.out.println(valueOf(a.hashSet(ex2[0], ex2[1]))); // 期待値: 2
        System.out.println(valueOf(a.hashSet(ex3[0], ex3[1]))); // 期待値: null

        System.out.println("--- optimal（最適解: 2ポインタ） ---");
        System.out.println(valueOf(a.optimal(ex1[0], ex1[1]))); // 期待値: 8
        System.out.println(valueOf(a.optimal(ex2[0], ex2[1]))); // 期待値: 2
        System.out.println(valueOf(a.optimal(ex3[0], ex3[1]))); // 期待値: null
    }

    /**
     * LeetCode のジャッジと同じ入力から2つのリストを作り、{headA, headB} を返す。
     * intersectVal != 0 なら、listA[skipA] 以降のノードを B の skipB 個目の後ろにも共有させる。
     */
    private static ListNode[] buildIntersected(int intersectVal, int[] listA, int[] listB, int skipA, int skipB) {
        if (intersectVal == 0) {
            return new ListNode[]{ListNode.of(listA), ListNode.of(listB)};
        }
        ListNode common = ListNode.of(Arrays.copyOfRange(listA, skipA, listA.length));
        ListNode headA = attach(Arrays.copyOfRange(listA, 0, skipA), common);
        ListNode headB = attach(Arrays.copyOfRange(listB, 0, skipB), common);
        return new ListNode[]{headA, headB};
    }

    /** prefix の値でリストを作り、その末尾に tail をつなぐ（prefix が空なら tail をそのまま返す）。 */
    private static ListNode attach(int[] prefix, ListNode tail) {
        ListNode dummy = new ListNode();
        ListNode cur = dummy;
        for (int v : prefix) {
            cur.next = new ListNode(v);
            cur = cur.next;
        }
        cur.next = tail;
        return dummy.next;
    }

    private static String valueOf(ListNode node) {
        return node == null ? "null" : String.valueOf(node.val);
    }
}
