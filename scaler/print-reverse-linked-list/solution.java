/**
 * Definition for singly-linked list.
 * class ListNode {
 *     public int val;
 *     public ListNode next;
 *     ListNode(int x) { val = x; next = null; }
 * }
 */
public class Solution {
    public void solve(ListNode A) {
        ListNode temp = A;
        ListNode aa = null;
        while(temp!=null){
            ListNode bb = new ListNode(temp.val);
            bb.next=aa;
            aa=bb;
            temp=temp.next;
        }
        while(aa!=null){
            System.out.print(aa.val + " ");
            aa=aa.next;
        }
        System.out.println();
    }
}
