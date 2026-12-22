public class Solution {
    public int bulbs(ArrayList<Integer> A) {
        int n=A.size();
        int i=0,ans=0;
        boolean flag=true;
        while(i<n)
        {
            if(flag==true){
                if(A.get(i)==1)i++;
                else
                  {
                  while(i<n&&A.get(i)==0){A.set(i,1);i++;}
                  ans++;flag=!flag;  
                  }
                }
            else{
               if(A.get(i)==0)i++;
                else
                  {
                  while(i<n&&A.get(i)==1){A.set(i,0);i++;}
                  ans++;flag=!flag;  
                  } 
            }  
        }
        return ans;
    }
}