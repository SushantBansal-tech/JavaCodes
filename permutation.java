import java.util.*;
class permutation {
    public static List<List<Integer>> permute(int nums[])
    {
          ArrayList<ArrayList<Integer>> sol=new ArrayList<>();
          ArrayList<Integer> digits=new ArrayList<>();
          ArrayList<Integer> ans=new ArrayList<>();
          for(int i=0;i<nums.length;i++)
          {
            digits.add(nums[i]);
          }
          return findpermutaton(digits,ans,sol);
    }
    public  static List<List<Integer>>findpermutaton(ArrayList<Integer> digits, ArrayList<Integer> ans, ArrayList<Integer> sol)
    {
        if(digits.size()==0)
        {
           // if(isSafe(ans))
           
            for(int j=0;j<ans.size();j++)
            {
                System.out.print(ans.get(j)+",");
            }
            System.out.println();
       // }
           
            return;

        }
        for(int i=0;i<digits.size();i++)
        {
            ArrayList<Integer> newdigits=new ArrayList<>();
            ans.add(digits.get(i));
           for(int j=0;j<digits.size();j++)
           {
            if(j!=i)
            newdigits.add(digits.get(j));
           }
            findpermutaton(newdigits,ans,sol);
            int  a=ans.size();
            ans.remove(--a);
        }
    }
}