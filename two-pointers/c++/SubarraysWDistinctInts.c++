int f(vector<int> &A, int B){
    int n=A.size(),i=0,j=0,ans=0;
    unordered_map<int,int>m;
    m[A[0]]++;
    
    while(j<n)
    {
        if(m.size()<=B)
        {
            j++;
            if(j<n)m[A[j]]++;
            ans+=j-i;
        }
        else{
            m[A[i]]--;
            if(!m[A[i]])m.erase(A[i]);
            i++;
        }
    }
    return ans;