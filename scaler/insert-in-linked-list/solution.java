/**
 * Definition for singly-linked list.
 * class ListNode {
 *     public int val;
 *     public ListNode next;
 *     ListNode(int x) { val = x; next = null; }
 * }
 */
public class Solution {
    public ListNode solve(ListNode A, int B, int C) {
        if(A==null) {
            ListNode ans = new ListNode(B);
            A=ans;
            return A;
        } else if (C==0) {
            ListNode ans = new ListNode(B);
            ans.next=A;
            A=ans;
            return A;
        } 
        ListNode aa = A;
        int size =0;
        while(aa!=null) {
            size++;
            aa=aa.next;
        }
        
        if (size<=C) {
            ListNode ans = new ListNode(B);
            ListNode temp = A;
            while(temp.next!=null){
                temp=temp.next;
            }
            temp.next=ans;
            return A;
        } else {
            ListNode temp = A;
            ListNode ans = new ListNode(B);
            for(int i=0;i<C-1;i++) {
                temp=temp.next;
            }
            ans.next = temp.next;
            temp.next=ans;
            return A;
        }
    }
}
