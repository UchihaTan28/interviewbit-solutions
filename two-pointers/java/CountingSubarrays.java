public class Solution {
    public int solve(int[] A, int B) {
        int n=A.length;
        int i=0, sum=0, ans=0;
        for(int j=0;j<n;j++)
        {
            sum+=A[j];
            while(sum>=B){sum-=A[i];i++;}
            ans+=j-i+1;
        }
        
        return ans;
    }
}