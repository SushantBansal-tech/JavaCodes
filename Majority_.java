import java.util.*;
public class Majority_ {
    public static int majorityelement(int nums[])
    {
        int max=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++)
        {
            max=Math.max(max,nums[i]);
        }
        int maj[]=new int[max+1];
        for(int i=0;i<nums.length;i++)
        {
            maj[nums[i]]++;
        }
        int mx=Integer.MIN_VALUE;
        int a=0;
        for(int i=0;i<maj.length;i++)
        {
            if(maj[i]>mx)
            {
               mx=maj[i];
               a=i;
            }
        }
        return a;

    }
    public static void main(String args[])
    {
        int nums[]={2,2,2,1,3,3,1,2};
        System.out.println( majorityelement(nums));

    }
    
}
