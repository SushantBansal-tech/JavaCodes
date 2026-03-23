import java.util.*;
public class Sum3 {
   static ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
    public static ArrayList<ArrayList<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
       for(int i=0;i<nums.length;i++)
       {
        int target=-nums[i];
        int lp=i+1;
        int hp=nums.length-1;
        while(lp<hp)
        {
           if(nums[lp]+nums[hp]==target)
           {
            ArrayList<Integer> a=new ArrayList<>();
             a.add(nums[i]);
            a.add(nums[lp]);
             a.add(nums[hp]);
             if(!ans.contains(a))
             ans.add(a);
             lp++;
             hp--;
           }
           else if(target>nums[lp]+nums[hp])
           lp++;
           else
           hp--;
            
        }
       }
      return ans;

        
    }
    public static void main(String args[])
    {
        int arr[]={-1,0,1,2,-1,-4,-2,-3,3,0,4};
       threeSum(arr);
       System.out.println(ans.size());
       for(int i=0;i<ans.size();i++)
       {
        ArrayList<Integer> s=ans.get(i);
        for(int j=0;j<s.size();j++)
        {
            System.out.print(s.get(j));
        }
        System.out.println();
       }
    

    }
    
}
