import java.util.*;
public class Lonely {
    public static void lonelynumber(ArrayList<Integer> nums)
    {
        int c=0;
        ArrayList<Integer> sol=new ArrayList<>();
        for(int i=0;i<nums.size();i++)
        {
            c=0;
            int n=nums.get(i);
            for(int j=0;j<nums.size();j++)
            {
                if(j==i)
                continue;
                else
                {
                    if(n!=nums.get(j) && (n+1)!=nums.get(j) && (n-1)!=nums.get(j))
                    c++;

                }
            }
            if(c==nums.size()-1)
            sol.add(n);
        }
        for(int i=0;i<sol.size();i++)
        {
            System.out.println(sol.get(i));
        }
    }
    public static void main(String args[])
    {
        ArrayList<Integer> nums=new ArrayList<>();
        nums.add(10);
        nums.add(6);
        nums.add(5);
        nums.add(8);
        lonelynumber(nums);
    }
}
