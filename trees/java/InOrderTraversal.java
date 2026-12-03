public class Solution {
    public int[] inorderTraversal(TreeNode A) {
        Deque<TreeNode> stk = new ArrayDeque<>();
        TreeNode curr = A; int i=0;
        int[] ans = new int[1000000];
        
        while(stk.isEmpty()==false || curr!=null)
        {
            if(curr!=null){stk.push(curr); curr = curr.left;}
            else
            {
                TreeNode temp = stk.pop();
                ans[i++] = temp.val;
                curr = temp.right;
            }
        }
        return Arrays.copyOf(ans, i);
    }
}
//
