int Solution::nchoc(int A, vector<int> &B) {
    int n=B.size();
    priority_queue<int>pq;
    long long total=0;
    if(!n||!A)return 0;
    for(int i=0;i<n;i++)pq.push(B[i]);
    
    for(int i=0;i<A&&pq.size()>0;i++)
    {
        int temp=pq.top();
        total=(total+temp)%1000000007;
        pq.pop();
        pq.push((int)floor(temp/2));
    }
    return total;
}