/**
 * Definition for binary tree
 * class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) {
 *      val = x;
 *      left=null;
 *      right=null;
 *     }
 * }
 */
public class Solution {
    public TreeNode rightMost(TreeNode A) {
        TreeNode temp = A.left;
        while(temp.right!=null && temp.right!=A){
            temp=temp.right;
        }
        return temp;
    }
    public int kthsmallest(TreeNode A, int B) {
        ArrayList<Integer> ans = new ArrayList<>();
        TreeNode curr = A;
        while(curr!=null){
            if(curr.left==null) {
                ans.add(curr.val);
                curr=curr.right;
            } else {
                TreeNode R = rightMost(curr);
                if(R.right==null) {
                    R.right=curr;
                    curr = curr.left;
                } else {
                    ans.add(curr.val);
                    R.right = null;
                    curr = curr.right;
                }
            }
        }
        return ans.get(B-1);
    }
}
