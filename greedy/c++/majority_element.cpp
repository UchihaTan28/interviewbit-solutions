int Solution::majorityElement(const vector<int> &A) {
    int n = A.size();
    int votes = 1, best_candidate = A[0];
    
    for(int i=1; i< n; i++)
    {
        A[i] == best_candidate? votes++: votes--;
        
        if(votes == 0) {best_candidate = A[i]; votes =1;}
    }
    
    return best_candidate;
}