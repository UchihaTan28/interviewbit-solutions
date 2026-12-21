public class Solution {
    public ArrayList<Integer> solve(ArrayList<Integer> A, int B) {
        int n=A.size();
        SortedMap<Integer, Integer> M= new TreeMap<Integer, Integer>(Collections.reverseOrder());
        for(int i=0;i<n;i++)M.put(A.get(i), i);
        if(B==0||n==1)return A;
        
        int i=0, swaps=0;
        for(Map.Entry<Integer, Integer> it: M.entrySet())
        {
            if(i>=n||swaps==B)break;
            if(A.get(i)==it.getKey())i++;
            else{
                int currKey=A.get(i);//1
                int j= it.getValue();//8
                Collections.swap(A, i, j);
                M.put(it.getKey(), i);
                M.put(currKey, j);
                swaps++;
                i++;
            }
        }
        return A;
    }
}