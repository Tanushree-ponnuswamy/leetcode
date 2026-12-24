
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {

        int lenA = 0;
        int lenB = 0;

        // Step 1: Find length of List A
        ListNode temp = headA;
        while(temp != null) {
            lenA++;
            temp = temp.next;
        }

        // Step 2: Find length of List B
        temp = headB;
        while(temp != null) {
            lenB++;
            temp = temp.next;
        }

        // Step 3: Move longer list ahead
        while(lenA > lenB) {
            headA = headA.next;
            lenA--;
        }

        while(lenB > lenA) {
            headB = headB.next;
            lenB--;
        }

        // Step 4: Find intersection
        while(headA != headB) {
            headA = headA.next;
            headB = headB.next;
        }

        return headA;
    }
}
