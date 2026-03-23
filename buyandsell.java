import java.util.*;
public class buyandsell {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        int buy,sell,profit=0,p1,p2,p;
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
       /*  for(int i=0;i<n;i++)
        {
            buy=a[i];
            for(int j=i+1;j<n;j++)
            {
               sell=a[j];
               if(sell>buy)
               {
                p=sell-buy;
                if(p>profit)
                {
                    profit=p;
                }
               }
            }
        }*/
        for(int i=0;i<n;i++)
        {
            buy=a[i];
            for(int j=i+1;j<n;j++)
            {
                sell=a[j];
                if(j==n-1)
               {  p=sell-buy;
                if(p>=profit)
                profit=p;
                break;
               }
               else if(sell>buy)
                {
                    p1=sell-buy;
                    if(j+1<n)
                    {  
                    buy=a[j+1];
                    for(int k=j+2;k<n;k++)
                    {
                        sell=a[k];
                        if(sell>buy)
                        {   
                        p2=sell-buy;
                        if(p1+p2>=profit)
                        profit=p1+p2; 
                        }
                    }
                    }
                }
            }
        }
        System.out.println(profit);
        sc.close();
        
        
    }
    
}
