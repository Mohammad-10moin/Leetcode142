import java.util.HashSet;

public class BruteForce {
    
/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
    public ListNode detectCycle(ListNode head) {
        HashSet<ListNode> present = new HashSet<ListNode>();
        ListNode temp = head;
        while(temp!=null){
            if(present.contains(temp)){
                return temp;
            }
            present.add(temp);
            temp = temp.next;
        }
        return null;
    }
}

class ListNode {
    int val;
    ListNode next;
    ListNode(int x) {
        val = x;
        next = null;
    }
}