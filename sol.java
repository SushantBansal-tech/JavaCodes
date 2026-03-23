import java.util.*;
public class sol 
{
    public static int maxProfit(int prices[])
    {
         int buyprice=Integer.MAX_VALUE;
         int maxprofit=0,mp=0;
         for(int i=0;i<prices.length;i++)
         {
            if(buyprice<prices[i])
            {  maxprofit=prices[i]-buyprice;
            if(maxprofit>mp)
            mp=maxprofit;
            else
            buyprice=prices[i];
         }
              return mp;
    }
    }    public static void main(String args[])
{
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int prices[]=new int[n];
    for(int i=0;i<n;i++){
        prices[i]=sc.nextInt();
    }
    int m=maxProfit(prices);
    System.out.println(m);
    sc.close();
}
}
