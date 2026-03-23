class remdup {
    public static  int removeDuplicates(int[] nums) {
        int i,j=0;
        int a[]=new int[nums.length];
        for(i=0;i<nums.length;i++)
        {
           // c=1;
            while(i<nums.length-1&&nums[i]==nums[i+1])
            {
               // c++;
                i++;
            }
              a[j++]=nums[i];
            
        }
        return j;
    }
    public static void main(String args[])
    {
          int nums[]={1,1,2};
          int k=removeDuplicates(nums);
          System.out.print(k);
    }
}