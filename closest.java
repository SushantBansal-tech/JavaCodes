import java.util.*;
public class closest {
    public static void main(String args[])
    {
        int nums[]={-1,2,1,-4};
    int target=1;
        Arrays.sort(nums);
        int ans=0;
         int sum=0;
        int diff=Integer.MAX_VALUE;
        // for(int i=0;i<nums.length;i++)
        // {
        //     for(int j=i+1;j<nums.length;j++)
        //     {
          
        //      for(int k=j+1;k<nums.length;k++)
        //         {
        //              sum=nums[i]+nums[j]+nums[k];
        //              if(Math.abs(sum-target)<=diff)
        //              {
        //                  diff=Math.abs(sum-target);
        //                  ans=sum;
        //              }

        //         }
        //     }
        // }
        for(int i=0;i<nums.length;i++)
        {
            int t=target-nums[i];
            int lp=i+1;
            int hp=nums.length-1;
            while(lp<hp)
            {
                if(nums[lp]+nums[hp]==t)
                {System.out.println(target);
                    break;
                }
                else if(nums[lp]+nums[hp]<t)
                {
                    sum=nums[lp]+nums[hp];
                     if(Math.abs(sum-t)<=diff)
                      {
                        diff=Math.abs(sum-t);
                        ans=sum;
                      }
                    lp++;
                }
                else
                {
                    if(Math.abs(sum-t)<=diff)
                      {
                        diff=Math.abs(sum-t);
                        ans=sum;
                      }
                    hp--;
                }
            }
        }
        System.out.println(ans);
        // return ans;
    }
}
