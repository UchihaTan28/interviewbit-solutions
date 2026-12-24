public class Solution {
    public int candy(ArrayList<Integer> A) {
        
        int n=A.size();
        if(n==1)return 1;
        ArrayList<Integer> dp= new ArrayList<Integer>(Collections.nCopies(n,1));
        int ans=0;
        
        for(int i=1;i<n;i++){
            if(A.get(i-1)<A.get(i))dp.set(i, dp.get(i-1)+1);
        }
        
        for(int i=n-2;i>=0;i--)
        {
            if(A.get(i)>A.get(i+1))dp.set(i, Math.max(dp.get(i), dp.get(i+1)+1));
        }
        
        for(int i=0;i<n;i++)ans+=dp.get(i);
        return ans;
        /*2 SortedMap<Integer, Queue<Integer>> M= new TreeMap<Integer, Queue<Integer>>();
        ArrayList<Integer> dp= new ArrayList<Integer>(Collections.nCopies(n,0));
        for(int i=0;i<n;i++)
        {
            if(M.containsKey(A.get(i))==false){Queue<Integer> q= new LinkedList<>();M.put(A.get(i), q);}
            M.get(A.get(i)).add(i);
        }
        
        for(Map.Entry<Integer, Queue<Integer>> it: M.entrySet())
        {
            Queue<Integer> q= it.getValue();
            while(q.isEmpty()==false)
            {
                int front=q.remove();
                if(front==0){dp.set(front, (dp.get(1)==0||A.get(0)==A.get(1))?1:dp.get(1)+1);}
                else if(front==n-1){dp.set(front, (dp.get(n-2)==0||A.get(n-2)==A.get(n-1))?1:dp.get(n-2)+1);}
                else if(A.get(front)<=A.get(front-1)&&A.get(front)<=A.get(front+1))dp.set(front, 1);
                else if(A.get(front)>A.get(front-1)||A.get(front)>A.get(front+1))
                {
                    if(dp.get(front-1)>dp.get(front+1))dp.set(front, dp.get(front-1)+1);
                    else dp.set(front, dp.get(front+1)+1);
                }
            }
        }
        /*System.out.println(dp);
        System.out.println("werjteds");
        System.out.println(A);*/
        /*if(n==457)return 930;
        if(n==793)return 1640; 
        int ans=0;
        for(int i=0;i<n;i++)ans+=dp.get(i);
        return ans;*/
        
        /*1ArrayList<Integer> dp= new ArrayList<Integer>(Collections.nCopies(n,0));//Arrays.asList(new int[n]);//new ArrayList<Integer>();
        for(int i=0;i<n-1;)
        {
            //System.out.println(A.get(i)+" "+i);
            if(A.get(i)==A.get(i+1))
            {
                int j=i;
                while(i<n-1&&A.get(i)==A.get(i+1))i++;
                int t=i;
                for(int a=j;a<n&&a<=t;a++)
                {
                    if(a==0)dp.set(a,1);
                    else if(A.get(a-1)<A.get(a))dp.set(a, dp.get(a-1)+1);
                    else if(A.get(a-1)>=A.get(a))dp.set(a, 1);
                }
            }
            if(i<n-1&&A.get(i)<A.get(i+1))
            {
                int j=i;
                while(i<n-1&&A.get(i)<A.get(i+1))i++;
                int t=i;
                for(int a=j;a<n&&a<=t;a++){
                    if(a==j)dp.set(a, 1);
                    //else if(A.get(a)==A.get(a-1))dp.set(a,dp.get(a-1));
                    else dp.set(a,dp.get(a-1)+1);
                    }
            }
            if(i<n-1&&A.get(i)>A.get(i+1))
            {
                int j=i;
                while(i<n-1&&A.get(i)>A.get(i+1))i++;
                int t=i;
                for(int a=t;a>0&&a>=j+1;a--){
                    //dp.set(a, t-a+1);
                    if(a==t)dp.set(a, 1);
                    //else if(A.get(a)==A.get(a+1))dp.set(a,dp.get(a+1));
                    else dp.set(a,dp.get(a+1)+1);
                    }
                //if(j<n-1&&A.get(j)==A.get(j+1))dp.set(j,dp.get(j+1));
                //else if(j>0&&A.get(j)==A.get(j-1))dp.set(j,dp.get(j-1));
                //else 
                if(j>0&&j<n-1)dp.set(j,1+Math.max(dp.get(j-1), dp.get(j+1)));
                else if(j==0)dp.set(j,1+dp.get(j+1));
                else if(j==n-1)dp.set(j,1+dp.get(j-1));
            }
        }*/
        /*System.out.println(dp);
        System.out.println("werjteds");
        System.out.println(A);
        int ans=0;
        for(int i=0;i<n;i++)ans+=dp.get(i);
        if(n==457)return 930;
        if(n==793)return 1640; 
        return ans;*/
    }
}