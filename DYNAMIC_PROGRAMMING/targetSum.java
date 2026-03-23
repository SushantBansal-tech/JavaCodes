import java.util.*;
public class targetSum {
    public static void main(String args[]){
        int arr[]={4,2,7,1,3};
        int n=arr.length;
        int targetsum=10;
        boolean dp[][]=new boolean[n+1][targetsum+1];
        for(int i=0;i<n+1;i++)
        {
            dp[i][0]=true;
        }

        for(int j=0;j<targetsum+1;j++)
        {
            dp[0][j]=false;
        }

        for(int i=1;i<n+1;i++)
        {
            for(int j=1;j<targetsum+1;j++)
            {
                int val=arr[i-1];
                if(val<=j && dp[i-1][j-val]==true)
                {
                    dp[i][j]=true;
                }
                else if(dp[i-1][j]==true)
                {
                    dp[i][j]=true;
                }
            }
        }

        System.out.println(dp[n][targetsum]);
        

    }
    
}
