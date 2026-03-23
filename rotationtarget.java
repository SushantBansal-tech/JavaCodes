import java.util.*;
class roationtarget {
    public static int search(int[] nums,int target)
     {
        int start=0,end=nums.length-1,mid;
       while(start<=end)
       {
       mid=(start+end)/2;
        if(target==nums[mid])
        return mid;
        else if(target>nums[mid])
        {start=mid+1;}
        else
        end=mid-1;
       }
       return 0;
      /*  start=mid+1;
       end=nums.length-1;
       while(start<=end)
       {
       mid=(start+end)/2;
        if(target==nums[mid]) 
        return mid;
        else if(target>nums[mid])
        {start=mid+1;}
        else
        end=mid-1;
       }*/
       
       
    }
    public static void main(String args[])
    {
        int nums[]={0,1,2,4,5,6,7};
        int k=3,temp,target=7;
        for(int i=0;i<k;i++)
        {
             temp=nums[i];
            nums[i]=nums[k+i];
            nums[k+i]=temp;
        }
        for(int i=k;i<nums.length;i++)
        {
            temp=nums[i];
            nums[i]=nums[nums.length-1];
            nums[nums.length-1]=temp;
        }
        int a=search(nums,target);
        System.out.println(a);
    }
}
