bool f2(int i, vector<int> &A, vector<int> &dp)
{
    if(i >= A.size()-1) return true;
    if(A[i]==0) return false;
    if(dp[i]!=-1) return dp[i];
    
    bool ans = false;
    for(int j=i+1; j<= std::min((int)A.size()-1, A[i]+i); j++)
    ans = ans || f2(j, A, dp);
    
    return dp[i]=ans;
}

int Solution::canJump(vector<int> &A) {
    int n=A.size();
    //cout<<(bool)0 << (int)false;
    vector<int> dp(n, -1); 
    //return f(A, 0, dp);
    //return f2(0, A, dp) == true? 1 : 0;
    int maxReachableIndex = 0;
    for(int i=0;i<n;i++)
    {
        if(i>maxReachableIndex) return false;
        if(A[i]+i> maxReachableIndex) maxReachableIndex= A[i]+i;
        if(maxReachableIndex >= n-1) return true;
    }
    return false;
    
    /*int lastFeasibleTile = n-1;
    for(int i=n-2;i>=0;i--)
   {
        if(A[i]+ i >= lastFeasibleTile) lastFeasibleTile = i;
   }
   return lastFeasibleTile == 0? 1 : 0;*/
   
    
    /*int n=A.size(); vector<int> dp2(n, -1);
    
    //return cJump(A, 0, dp2); //top dpwn
    if(n==1||n==0)return 1;
    int maxReach= n-1;
    for(int i=n-2;i>=0;i--)
    {
        if(i+A[i]>=maxReach) maxReach= i;
    }
    return maxReach==0?1:0;
    */
    //return
}