/**
 * Definition for singly-linked list.
 * class ListNode {
 *     public int val;
 *     public ListNode next;
 *     ListNode(int x) { val = x; next = null; }
 * }
 */
public class Solution {
    public ListNode solve(ListNode A, int B) {
        if(A==null){
            return A;
        } else {
            ListNode temp = A;
            if (B==0){
                A=A.next;
                return A;
            }
            for(int i=0;i<B-1;i++){
                temp=temp.next;
            }
            if (temp.next==null){
                return A;
            } else if (temp.next.next==null){
                temp.next=null;
                return A;
            } else {
                temp.next=temp.next.next;
                return A;
            }

        }
    }
}
