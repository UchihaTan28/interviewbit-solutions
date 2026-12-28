public class Solution {
    public class cmpr implements Comparator<int[]>
    {
        public int compare(int[] a, int[] b)
        {return a[0] - b[0];} 
    }
    public int solve(int[][] A) {
        int n = A.length;
        if(n<=1) return n;
        Arrays.sort(A, new cmpr());
        
        int ans = 1;
        PriorityQueue<Integer> pq = new PriorityQueue<Integer>();
        pq.add(A[0][1]);
        
        for(int i=1; i<n; i++)
        {
            while((pq.isEmpty() == false) && A[i][0] >= pq.peek()){pq.poll();}
            pq.add(A[i][1]);
            
            ans = Math.max(ans, pq.size());
        } 
        return ans;
    }
}