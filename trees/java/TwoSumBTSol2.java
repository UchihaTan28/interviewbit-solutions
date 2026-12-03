public class Solution {
    public int t2Sum(TreeNode A, int B) {
        Deque<TreeNode> stk = new ArrayDeque<>();
        HashSet<Integer> set = new HashSet<Integer>();
        TreeNode curr = A;
        
        while(stk.isEmpty()==false || curr!= null)
        {
            if(curr != null){ stk.push(curr); curr = curr.left;}
            else
            {
                TreeNode temp = stk.pop();
                if(set.contains( temp.val ) == true) return 1;
                set.add( B - temp.val );
                curr = temp.right;
            }
        }
        return 0;
    }
}

// O(N) tc
// O(N) sc