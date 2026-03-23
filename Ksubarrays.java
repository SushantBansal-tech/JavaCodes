import java.util.*;
public class Ksubarrays {
    public static void main(String args[])
    {
        int arr[]={1,5,7,8,9};
        int k=4;
        int maxsum=Integer.MIN_VALUE;
        int sum=0;
        int a=arr.length%k;
        if(a==0)
        a=k;
        for(int i=0;i<=a;i++)
        {
               sum+=arr[i];
        }
        maxsum=Math.max(maxsum,sum);
        sum=0;
        for(int i=a+1;i<arr.length;i++)
        {
            sum+=arr[i];
            maxsum=Math.max(maxsum,sum);
            sum=0;
        }
        System.out.println(maxsum);
    }
}
