import java.util.*;
public class Frequent {
    public static int times(ArrayList<Integer> nums, int key)
    {
        int c=0,ans=0;
        int c1=Integer.MIN_VALUE;
        for(int i=0;i<nums.size();i++)
        {
            int target=nums.get(i);
            for(int j=0;j<nums.size();j++)
            {
              if(target==nums.get(j))
              c++;
            }
            if(c>=c1)
            {
                c1=c;
                if(i==key)
                 ans=target;
            }
        }
        return ans;
    }
    public static void main(String args[])
    {
        ArrayList<Integer> nums=new ArrayList<>();
        nums.add(2);
        nums.add(2);
        nums.add(2);
        nums.add(2);
        nums.add(3);
        int key=2;
        System.out.println(times(nums,key));
    }
    
}
