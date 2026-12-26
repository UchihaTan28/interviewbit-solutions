public class Solution {
    public int mice(ArrayList<Integer> A, ArrayList<Integer> B) {
        Collections.sort(A);
        Collections.sort(B);
        int n=A.size();
        int ans=Math.abs(A.get(0)-B.get(0));
        for(int i=0;i<n;i++)
        {
            ans=Math.max(ans, Math.abs(A.get(i)-B.get(i)));
        }
        return ans;
    }
}