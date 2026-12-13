/**
 * Definition for singly-linked list.
 * class ListNode {
 *     public int val;
 *     public ListNode next;
 *     ListNode(int x) { val = x; next = null; }
 * }
 */
public class Solution {
    public int solve(ListNode A) {
        ListNode temp = A;
        if (temp.next==null){
            return 1;
        }
        while(temp.next!=null) {
            if(temp.val>temp.next.val){
                return 0;
            }
            temp=temp.next;
        }
        return 1;
    }
}
