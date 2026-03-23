public class serachinsert {
    public static  int searchInsert(int[] nums, int target)
    {
        int l=0,h=nums.length-1,mid;
        while(l<=h)
        {
            mid=(l+h)/2;
            if(target==nums[mid])
            {return mid;}
            else if(target>nums[mid])
            l=mid+1;
            else
            h=mid-1;
        }
        return l;
    }
        public static void main(String args[])
        {
            int nums[]={1,3,5,6};
            int target=7;
            int k=searchInsert(nums,target);
            System.out.println(k);
        }
    }
    

