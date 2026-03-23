import java.util.*;
public class pair {
    public static int subarray(int num[])
    {
        int max=Integer.MIN_VALUE;
        int curr=0;
        int prefix[]=new int[num.length];
        prefix[0]=num[0];
        for(int i=1;i<num.length;i++)
        {
            prefix[i]=prefix[i-1]+num[i];
        }
        for(int i=0;i<num.length;i++)
        {
            for(int j=i;j<num.length;j++)
            {
                curr=0;
               /*  for(int k=i;k<=j;k++)
                {
                    //System.out.print(num[k]+",");
                    curr+=num[k];
                }*/
                curr=i==0?prefix[j]:prefix[j]-prefix[i-1];
                //System.out.print(" ");
                if(curr>max)
                max=curr;
            }
            //System.out.println();
        }
        return max;
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int num[]=new int[n];
         for(int i=0;i<num.length;i++)
         {
            num[i]=sc.nextInt();
         }
         int max=subarray(num);
         System.out.println(max);
         sc.close();

    }
    
}
