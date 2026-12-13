
//             } else {
//                 level = 0;
//                 int size = ans2.size();
//                 for(int i=0;i<size;i++) {
//                     TreeNode curr = ans2.pop();
//                     sub.add(curr.val);

//                     if(curr.right!=null){
//                         ans.push(curr.right);
//                     }
//                     if(curr.left!=null){
//                         ans.push(curr.left);
//                     }
//                 }
//             }
//             ans1.add(sub);
//         }

//         return ans1;
//     }
// }



public class Solution {
    public ArrayList<ArrayList<Integer>> zigzagLevelOrder(TreeNode A) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        Stack<TreeNode> ans1 = new Stack<>();
        Stack<TreeNode> ans2 = new Stack<>();
        ans1.push(A);
        int level = 0;

        while(!ans1.isEmpty() || !ans2.isEmpty()){
            ArrayList<Integer> temp = new ArrayList<>();

            if(level==0) {
                level=1;
                int size = ans1.size();
                for(int i=0;i<size;i++) {
                    TreeNode curr = ans1.pop();
                    temp.add(curr.val);
                    if(curr.left!=null){
                        ans2.push(curr.left);
                    }
                    if(curr.right!=null){
                        ans2.push(curr.right);
                    }
                }
            } else {
                level=0;
                int size = ans2.size();
                for(int i=0;i<size;i++) {
                    TreeNode curr = ans2.pop();
                    temp.add(curr.val);
                    if(curr.right!=null){
                        ans1.push(curr.right);
                    }
                    if(curr.left!=null){
                        ans1.push(curr.left);
                    }
                }
            }
            ans.add(temp);
        }
        return ans;
    }
}
