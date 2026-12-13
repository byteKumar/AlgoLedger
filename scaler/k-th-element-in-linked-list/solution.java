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
        ListNode temp = A;
        for(int i=0;i<B;i++){
            temp=temp.next;
        }
        return temp.val;
    }
}
