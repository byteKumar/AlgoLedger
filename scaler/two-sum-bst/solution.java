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
    public int t2Sum(TreeNode A, int B) {
        Stack<TreeNode> s1 = new Stack<>();
        Stack<TreeNode> s2 = new Stack<>();
        TreeNode current1 = A;
        TreeNode current2 = A;

        while( (current1!=null || s1.size()>0) || (current2!=null || s2.size()>0) ) {
            if (current1!=null || current2!=null) {
                if(current1!=null){
                    s1.push(current1);
                    current1=current1.left;
                } else {
                    s2.push(current2);
                    current2=current2.right;
                }
            } else {
                TreeNode val1 = s1.peek();
                TreeNode val2 = s2.peek();
                int sum = val1.val + val2.val;
                if(val1.val==val2.val){
                    break;
                } else if(sum==B){
                    return 1;
                } else if (sum<B) {
                    s1.pop();
                    current1=val1.right;
                } else {
                    s2.pop();
                    current2=val2.left;
                }
            }
        }
        return 0;
    }
}
