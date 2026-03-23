import java.util.*;
public class Monotonic {
    public static boolean checkmonotonic(ArrayList<Integer> nums)
    {
        int c1=0,c2=0;
        for(int i=0;i<nums.size()-1;i++)
        {
            if(nums.get(i)<=nums.get(i+1))
            c1++;
            if(nums.get(i)>=nums.get(i+1))
            c2++;
        }
        if(c1==nums.size()-1||c2==nums.size()-1)
        return true;
        else
        return false;
    }
    public static void main(String args[])
    {
        ArrayList<Integer> nums=new ArrayList<>();
        nums.add(2);
        nums.add(3);
        nums.add(2);
        nums.add(1);
        if(checkmonotonic(nums)==false)
        System.out.println("FALSE");
        else
        System.out.println("TRUE");
    }
    
}
