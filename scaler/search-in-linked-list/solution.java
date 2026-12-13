/**
 * Definition for singly-linked list.
 * class ListNode {
 *     public int val;
 *     public ListNode next;
 *     ListNode(int x) { val = x; next = null; }
 * }
 */
public class Solution {
    public int solve(ListNode A, int B) {
        if(A==null) {
            return 0;
        }
        ListNode temp = A;
        while(temp != null) {
            if(temp.val == B) {
                return 1;
            }
            temp=temp.next;
        }
        return 0;
    }
}
