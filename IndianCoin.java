import java.util.*;

public class IndianCoin {
    public static void main(String args[])
    { 
    Integer coins[]={1,2,5,10,20,100,500,1000,2000};
     
   Arrays.sort(coins, Comparator.reverseOrder());
   int count=0;
   int amount=2167;

   for(int i=0;i<coins.length;i++)
   {
    if(coins[i]<=amount)
    {
        while(coins[i]<=amount)
        {
            count++;
            amount-=coins[i];
        }
    }
   }
  
   System.out.println(count);
}
    
}
