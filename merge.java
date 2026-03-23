import java.util.*;
class merge {
   
      public static void main(String args[])
      {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int nums[]=new int[n];
       // boolean a=false;
       int c=0;
        for(int i=0;i<n;i++)
        {
            nums[i]=sc.nextInt();
        }
        for(int i=0;i<nums.length;i++)
        {
           // if(a==true)
           // break;
           // else
           // {  
            for(int j=0;j<nums.length;j++)
           {
            c=0;
                //if(j!=i)
                //{  
                if(nums[i]==nums[j])
                {
                    //a=true;
                    c++;
                }
                if(c>n/3)
                System.out.println(nums[i]);
              //  }
            }
            // }
        }
      }  
}
