import java.util.*;
public class triplet {
    public static void sum(int num[])
    {
        int s;
        for(int i=0;i<num.length;i++)
        {
            for(int j=i+1;j<num.length-1;j++)
            {
                //for(int k=j+1;k<num.length;k++)
                //{
                    s=num[i]+num[j]+num[j+1];
                    if(s==0)
                    System.out.println(num[i]+","+num[j]+","+num[j+1]);
                //}
            }
        }
    }
    public static void main(String args[])
    {
           int num[]={-1,0,1,2,-1,-4};
           sum(num);
    }
    
}
