public int majorityElement(final List<Integer> A) {
        int n=A.size();
        int votes=1, res=A.get(0);
        for(int i=1;i<n;i++)
        {
            if(A.get(i)==res)votes++;
            else votes--;
            if(votes==-1)
            {
                res=A.get(i);
                votes=1;
            }
        }
        return res;
    }