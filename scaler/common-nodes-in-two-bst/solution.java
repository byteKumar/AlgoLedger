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
    public int solve(TreeNode A, TreeNode B) {
        int temp = (int) common(A,B);
        return temp;
    }

    public long common(TreeNode root1, TreeNode root2) {
        int mod = 1000000007;
        long sum = 0;
        Stack<TreeNode> s1 = new Stack<>(); 
        Stack<TreeNode> s2 = new Stack<>(); 

        while(true) {
            if(root1!=null) {
                s1.push(root1);
                root1=root1.left;
            } else if (root2!=null) {
                s2.push(root2);
                root2=root2.left;
            } else if (!s1.isEmpty() && !s2.isEmpty()) {
                root1 = s1.peek();
                root2 = s2.peek();
                if(root1.val==root2.val) {
                    long t = (long) root1.val;
                    sum = ((sum%mod) + (t%mod)) %mod;
                    s1.pop();
                    s2.pop();

                    root1=root1.right;
                    root2=root2.right;
                } else if (root1.val<root2.val) {
                    s1.pop();
                    root1=root1.right;
                    root2=null;
                } else if (root1.val > root2.val) {
                    s2.pop();
                    root2=root2.right;
                    root1=null;
                }
            } else {
                break;
            }
        }
        return sum;
    }
}
