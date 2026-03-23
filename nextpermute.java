import java.util.*;
class nextpermute {
    static List<List<Integer>> ans=new ArrayList<>();
    public static  void nextPermutation(int[] nums) {
        int dup[]=new int[nums.length];
        for(int i=0;i<nums.length;i++)
        {
            dup[i]=nums[i];
        }
        Arrays.sort(nums);
        List<Integer> a=new ArrayList<>();
         List<Integer> b=new ArrayList<>();
         int x=0;
         for(int i=0;i<nums.length;i++)
         {
             a.add(nums[i]);
         }
         permutation(a,b);
         for(int i=0;i<ans.size();i++)
         {
             x=0;
             List<Integer> d=ans.get(i);
             for(int j=0;j<d.size();j++)
             {
                 if(dup[j]==d.get(j))
                 x++;
             }
             if(x==d.size())
             {
                  List<Integer> e=new ArrayList<>();
                 if(i>=0 && i<ans.size()-1)
                 e=ans.get(i+1);

                 for(int k=0;k<e.size();k++)
                 {
                     System.out.print(e.get(k)+",");
                 }
                 return ;
             }

         }
         
        return ;
    }
      
      public static void permutation(List<Integer> a,List<Integer> b)
    {
        if(a.size()==0)
        {
           ans.add(b);
           return ;
        }
        for(int i=0;i<a.size();i++)
        {
            int x=a.get(i);
            b.add(x);
            List<Integer> c=new ArrayList<>();
            for(int j=0;j<a.size();j++)
            {
                if(j!=i)
                c.add(a.get(j));
            }
           
            permutation(new ArrayList(c),new ArrayList(b));
             int y=b.size();
             b.remove(y-1);
        }
    }
    public  static void main(String args[])
    {
        int nums[]={1,1,5};
        nextPermutation(nums);
    }
}