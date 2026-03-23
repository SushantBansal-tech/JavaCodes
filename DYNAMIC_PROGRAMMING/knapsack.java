import java.util.*;
public class knapsack {
    public static int knapsack01(int wt[],int val[],int W){
        int n=val.length;
        int dp[][]=new int[n+1][W+1];

        for(int i=0;i<n+1;i++){
            dp[i][0]=0;

        }
        for(int j=0;j<W+1;j++){
            dp[0][j]=0;
            
        }

        for(int i=1;i<n+1;i++){
            for(int j=1;j<W+1;j++){
                int v=val[i-1];
                int w=wt[i-1];
                if(w<=j){
                    int include=v+dp[i-1][j-w];
                    int exclude=dp[i-1][j];
                    dp[i][j]=Math.max(include,exclude);
                }
                else
                {
                    dp[i][j]=dp[i-1][j];
                }
            }
        }
        return dp[n][W];
    }
    public static int UnboundedKnapsack(int coins[],int sum){
        int n=coins.length;
        int dp[][]=new int[n+1][sum+1];

        for(int i=0;i<n+1;i++){
            dp[i][0]=1;

        }
        for(int j=1;j<sum+1;j++){
            dp[0][j]=0;
            
        }

        for(int i=1;i<n+1;i++){
            for(int j=1;j<sum+1;j++){
                int v=coins[i-1];
                if(v<j){
                    dp[i][j]= Math.min(dp[i][j-v],1+dp[i-1][j]);
                }
                else
                {
                    dp[i][j]=dp[i-1][j];
                }
            }
        }
        print(dp);
        return dp[n][sum];
    }
    public static void print(int dp[][]){
        for(int i=0;i<dp.length;i++){
            for(int j=0;j<dp[0].length;j++)
            {
                System.out.print(dp[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        int val[]={60,28,20,24};
        int wt[]={10,7,4,2};
        int W=11;
        int coins[]={1,2,5};
        int sum=11;
        int ans=knapsack01(wt,val,W);
        System.out.println(ans);

    }
    
}
