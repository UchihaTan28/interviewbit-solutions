int Solution::threeSumClosest(vector<int> &A, int B) {
    sort(A.begin(),A.end());
    int n=A.size();
    int i=0,k=1,j=n-1,sum=A[0]+A[1]+A[2], ans=sum;
    
    for(int k=0;k<n;k++)
    {
        int i=0,j=n-1;
        while(i<j)
        {
            //sum=min(sum, abs(B-A[i]-A[j]-A[k]));
            //if(abs(B-A[i]-A[j]-A[k])<sum){sum=abs(B-(A[i]+A[j]+A[k]));ans=A[i]+A[j]+A[k];}
            if(abs(B-A[i]-A[j]-A[k])<abs(B-ans)){ans=A[i]+A[j]+A[k];}
            if(A[i]+A[j]+A[k]==B)return B;
            else if(A[i]+A[j]+A[k]<B)i++;
            else if(A[i]+A[j]+A[k]>B)j--;
            if(k==i)i++;
            else if(k==j)j--;
        }
    }
    return ans;
    
   }