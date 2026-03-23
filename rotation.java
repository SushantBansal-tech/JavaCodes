class rotation {
    public static int[] search(int[] nums, int target) {
        int temp[]=new int[target];
        for(int i=0;i<target;i++)
        {
            temp[i]=nums[i];
        }
        for(int i=0;i<target+1;i++)
        {
            nums[i]=nums[target+i];
        }
        for(int i=target+1;i<nums.length;i++)
        {
            nums[i]=temp[i-target-1];
        }
              return nums;
        
    }
    public static void main(String args[])
    {
    // Scanner sc=new Scanner(System.in);
     //int n=sc.nextInt();
     int target=3;
     int nums[]={0,1,2,4,5,6,7};
     
     int ans[]=search(nums,target);
     for(int i=0;i<nums.length;i++)
     {
         System.out.println(ans[i]);
     }
     
    }
}