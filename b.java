import java.util.*;
class b {
    public static  int[] searchInsert(int[] nums, int target)
    {
        int b[]=new int[1];
        int mid,l=0,h=nums.length-1,c=0;
        while(l>=h)
        {
            mid=(l+h)/2;
            if(target==nums[mid])
            {
                c++;
                b[0]=mid;
                return b;
                //break;
            }
            if(target>nums[mid])
            l=mid+1;
            else
            h=mid-1;
        }
       /*if(c>0)
        {
              
        return mid;
        }
        else
        {
            int b;
            for(int i=0;i<nums.length-1;i++)
            {
                if(target>nums[i]&&target<nums[i+1])
                {
                    b=i;
                }
            }
            return b;
        }*/
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int target=sc.nextInt();
        int nums[]=new int[n];
        for(int i=0;i<n;i++)
        {
            nums[i]=sc.nextInt();
        }
        int a[]=searchInsert(nums,target);
       
            System.out.println(a);
        
        
    }
}