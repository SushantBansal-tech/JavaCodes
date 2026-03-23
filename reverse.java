import java.util.*;
public class reverse {
    public static void revarr(int num[])
    {
        int start=0;
        int end=num.length-1;
        while(start<end)
        {
            int temp=num[end];
            num[end]=num[start];
            num[start]=temp;
            start++;
            end--;
        }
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
        revarr(num);
         for(int i=0;i<num.length;i++)
         {
            System.out.print(num[i]+" ");
         }
         sc.close();
    }
    
}
