package common;

/**
 * LeetCode と同じ単方向連結リストのノード。
 *
 * 使い方:
 *   ListNode head = ListNode.of(1, 2, 3);   // 1 -> 2 -> 3
 *   System.out.println(head);               // "1 -> 2 -> 3"
 */
public class ListNode {
    public int val;
    public ListNode next;

    public ListNode() {}

    public ListNode(int val) {
        this.val = val;
    }

    public ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }

    /** 配列から連結リストを作る。引数が空なら null（空リスト）を返す。 */
    public static ListNode of(int... values) {
        ListNode dummy = new ListNode();
        ListNode tail = dummy;
        for (int v : values) {
            tail.next = new ListNode(v);
            tail = tail.next;
        }
        return dummy.next;
    }

    /** 連結リストを "1 -> 2 -> 3" の形の文字列にする。null なら "[]"。 */
    public static String toString(ListNode head) {
        if (head == null) {
            return "[]";
        }
        return head.toString();
    }

    /** このノードから末尾までを "1 -> 2 -> 3" の形で表示する（循環していたら途中で打ち切る）。 */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        ListNode cur = this;
        int count = 0;
        while (cur != null) {
            if (count > 0) {
                sb.append(" -> ");
            }
            if (count == 1000) {
                sb.append("...（循環している可能性あり）");
                break;
            }
            sb.append(cur.val);
            cur = cur.next;
            count++;
        }
        return sb.toString();
    }
}
