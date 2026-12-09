package problems.p0234_palindrome_linked_list;

import java.util.*;

import common.ListNode;

/**
 * 234. Palindrome Linked List の解答
 * 解説: problems/p0234_palindrome_linked_list/explanation.md（./run.sh 234 e）
 * 実行: ./run.sh 234 a
 */
public class Answer {

    /**
     * 愚直解（ArrayList にコピー）: 値を配列リストに移し、両端から2ポインタで比べる。
     * 時間 O(n) / 空間 O(n)
     */
    public boolean bruteForce(ListNode head) {
        List<Integer> values = new ArrayList<>();
        for (ListNode cur = head; cur != null; cur = cur.next) {
            values.add(cur.val);
        }
        int left = 0;
        int right = values.size() - 1;
        while (left < right) {
            if (!values.get(left).equals(values.get(right))) { // Integer どうしなので equals で比べる
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    /**
     * 最適解（後半反転）: slow/fast で中央を見つけ、後半を反転して前半と比べる。最後に後半を元に戻す。
     * 時間 O(n) / 空間 O(1)
     */
    public boolean optimal(ListNode head) {
        // 1. 前半の末尾を探す（奇数個なら真ん中のノード）
        ListNode slow = head;
        ListNode fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // 2. 後半を反転して、前半と先頭から比べる
        ListNode secondHead = reverse(slow.next);
        boolean result = true;
        ListNode p1 = head;
        ListNode p2 = secondHead;
        while (p2 != null) {
            if (p1.val != p2.val) {
                result = false;
                break;
            }
            p1 = p1.next;
            p2 = p2.next;
        }

        // 3. 後半を反転し直して、入力のリストを元の形に戻す
        slow.next = reverse(secondHead);
        return result;
    }

    private ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode cur = head;
        while (cur != null) {
            ListNode next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }
        return prev;
    }

    public static void main(String[] args) {
        Answer a = new Answer();

        System.out.println("--- bruteForce（愚直解: ArrayList にコピー） ---");
        System.out.println(a.bruteForce(ListNode.of(1, 2, 2, 1))); // 期待値: true
        System.out.println(a.bruteForce(ListNode.of(1, 2)));       // 期待値: false

        System.out.println("--- optimal（最適解: 後半反転） ---");
        System.out.println(a.optimal(ListNode.of(1, 2, 2, 1))); // 期待値: true
        System.out.println(a.optimal(ListNode.of(1, 2)));       // 期待値: false
    }
}
