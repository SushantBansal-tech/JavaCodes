import java.util.*;
public class buysell {
    public static int buyasell(int num[])
    {
         int buyprice=Integer.MAX_VALUE;
         int maxprofit=0,mp=0;
         for(int i=0;i<num.length;i++)
         {
            if(buyprice<num[i])
            {maxprofit=num[i]-buyprice;
               if(maxprofit>mp)
               mp=maxprofit;
            }
            else
            buyprice=num[i];
         }
              return mp;
    }
    public static void main(String args[])
{
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int num[]=new int[n];
    for(int i=0;i<n;i++){
        num[i]=sc.nextInt();
    }
    int mp=buyasell(num);
    System.out.println(mp);
    sc.close();
}
}
