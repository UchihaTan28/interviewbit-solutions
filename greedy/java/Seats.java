public int seats(String A) {
        
        int n=A.length();
        int i=0,j=n-1;
        while(i<n&&A.charAt(i)=='.')i++;
        while(j>=0&&A.charAt(j)=='.')j--;
        if(j<=i)return 0;
        A=A.substring(i,j+1);
        n=A.length();
        
        int median1=0, median2=0, count=0;
        for( i=0;i<n;i++)if(A.charAt(i)=='x')count++;
        
        if(count%2==1)median1=median2=count/2+1;
        else {median1=count/2; median2=count/2+1;}
        int l=-1,r=-1;
        
        count=0; 
        for( i=0;i<n;i++){
            if(A.charAt(i)=='x')count++;
            if(count==median1)l=i;
            if(count==median2){r=i;break;}
        }
        if(count==0||count==1)return 0;
        int L=l,R=r;
        long steps_left=0, steps_right=0, total;
        for( i=l;i>=0;i--){
            if(A.charAt(i)=='x'){steps_left+=(l-i)%10000003;l--;}
        }
        
        for( j=r;j<n;j++){
            if(A.charAt(j)=='x'){steps_right+=(j-r)%10000003;r++;}
        }
        total=(steps_left+steps_right)%10000003;
        
        if(L!=R){total=(total+((R-L-1)*median1)%10000003)%10000003;}
        return (int)total;//(steps_left+steps_right)%10000003; 
    }