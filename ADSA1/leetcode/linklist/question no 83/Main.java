import java.util.Scanner;

class ListNode {
    int val;
    ListNode next;
    ListNode(int val) { this.val = val; }
}

class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode current = head;
        while (current != null && current.next != null) {
            if (current.val == current.next.val) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }
        return head;
    }
}

public class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            if (n == 0) {
                System.out.println("Empty list");
                return;
            }
            ListNode head = new ListNode(sc.nextInt());
            ListNode current = head;
            for (int i = 1; i < n; i++) {
                current.next = new ListNode(sc.nextInt());
                current = current.next;
            }
            Solution sol = new Solution();
            ListNode result = sol.deleteDuplicates(head);
            while (result != null) {
                System.out.print(result.val + " ");
                result = result.next;
            }
        }
    }
}
