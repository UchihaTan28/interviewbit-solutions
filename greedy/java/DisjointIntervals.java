//import java.util.Collections.*;
class cmpr implements Comparator<ArrayList<Integer>>
{
    public int compare(ArrayList<Integer> x, ArrayList<Integer> y)
    {
        //if(x.get(0)<y.get(0))return true;
        //return false;
        return x.get(0)-y.get(0);
    }
}
public class Solution {
    public int solve(ArrayList<ArrayList<Integer>> A) {
        Collections.sort(A, new cmpr());
        //System.out.println(A);
        int n=A.size();
        //int streak=1,ans=1;
        int count=1,ans=1;
        int large=A.get(n-1).get(0);
        for(int i=n-2;i>=0;i--)
        {
            if(A.get(i).get(1)<large)
            {
                ans++; large=A.get(i).get(0);
                //ans=Math.max(ans, streak);
            }
            //else streak=1;
        }
        return ans;
    }
}