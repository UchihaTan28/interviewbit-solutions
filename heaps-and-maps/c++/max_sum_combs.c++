vector<int> Solution::solve(vector<int> &A, vector<int> &B, int C) {
    priority_queue<pair<int, pair<int, int>>> pq;
    // first int is the value itself, next 2 int are the position of 
    // val's constituent vals in A and B
    set<pair<int, int>> s; //  position of val's constituent vals in A and B
    // used to not allow repeat indices
    int n = A.size();
    sort(A.begin(), A.end());
    sort(B.begin(), B.end());
    
    pq.push(make_pair(A[n-1]+B[n-1], make_pair(n-1, n-1)));
    // sum of last ele of A and B is largest. Push it
    s.insert(make_pair(n-1, n-1));
    
    vector<int> ans;
    int k = n; // we want only k ie. n elements in ans.
    while(k--){
        pair<int, pair<int, int>> top = pq.top(); pq.pop();
        ans.push_back(top.first); // only the largest value 
        int L = top.second.first; // index of consitutent ele in A
        int R = top.second.second; // same but in B
        
        if(R>0 && L>= 0 && s.find(make_pair(L, R-1)) == s.end()){
            // if this pair has not been created before
            pq.push(make_pair(A[L]+B[R-1], make_pair(L, R-1)));
            s.insert(make_pair(L,R-1));
        }
        if(R>=0 && L>0 && s.find(make_pair(L-1, R)) == s.end()){
            // if this pair has not been created before
            pq.push(make_pair(A[L-1]+B[R], make_pair(L-1, R)));
            s.insert(make_pair(L-1,R));
        }
    }
    
    ans.erase(ans.begin()+C,ans.end());
    return ans;
    
}