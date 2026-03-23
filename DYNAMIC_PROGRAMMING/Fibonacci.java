//package DYNAMIC_PROGRAMMING;

public class Fibonacci {

    public static int fibmemoization(int n,int f[])
    {
        if(n==1 || n==0)
        return n;

        if(f[n]!=0)
        {
            return f[n];
        }

        f[n]=fibmemoization(n-1,f)+fibmemoization(n-2,f);
        return f[n];
    }

    public static int fibtabulation(int n)
    {
        int dp[]=new int[n+1];
        dp[0]=0;
        dp[1]=1;

        for(int i=2;i<=n;i++)
        {
            dp[i]=dp[i-1]+dp[i-2];
        }
        return dp[n];
    }
    public static void main(String args[]){
        int n=10;
        int dp1[]=new int[n+1];
        //fibmemoization(n,dp1);
        System.out.println(fibtabulation(n));
    }
    
}
