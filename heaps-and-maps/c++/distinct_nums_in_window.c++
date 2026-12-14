    unordered_map<int,int>m;
    vector<int>ans;
    int n=A.size();
    
    if(B==1){vector<int>a(n,1);return a;}
    
    for(int i=0;i<B;i++)m[A[i]]++;
    ans.push_back(m.size());
    
    for(int i=0;i<n-B;i++)
    {
       m[A[i]]--;
       m[A[i+B]]++;
       if(m[A[i]]==0)m.erase(A[i]);
       ans.push_back(m.size());
    }
    return ans;
}