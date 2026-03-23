import java.util.*;
class pivot {
    public static int pivotIndex(int[] nums) {
     int l=0,r=nums.length-1,mid;
     while(l<=r)
     { 
         int s1=0,s2=0;
         mid=(l+r)/2;
         for(int i=0;i<mid;i++){
             s1+=nums[i];
         }
         for(int i=mid+1;i<nums.length;i++)
         {
             s2+=nums[i];
         }
         if(s1==s2)
         return mid;
         else if(s1>s2)
         r=mid-1;
         else if(s1<0)
         r=mid;
         else
         l=mid+1;
     }
     return -1;
    }
          public static void main(String args[])
          {
              Scanner sc=new Scanner(System.in);
              int n=sc.nextInt();
              int nums[]=new int[n];
              for(int i=0;i<n;i++)
              {
                  nums[i]=sc.nextInt();
              }
                   System.out.println(pivotIndex(nums));
                   sc.close();
          }
}