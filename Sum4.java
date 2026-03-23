import java.util.*;
import java.math.BigInteger;
public class Sum4 {
    public static void main(String args[])
    {
        int nums[]={1000000000,1000000000,1000000000,1000000000};
        int target=-294967296;
        int lp=0;
        int hp=nums.length-1;
        BigInteger  nt= new BigInteger("");
        while(lp<hp)
        {
            int l=lp+1;
            int h=hp-1;
               nt= nt.add(target-(nums[lp]+nums[hp]));
            while(l<h)
            {
                 BigInteger sum= new BigInteger("nums[l]+nums[h]");
                if(sum==nt)
                {
                    System.out.print(nums[lp]);
                    System.out.print(nums[l]);
                    System.out.print(nums[h]);
                    System.out.println(nums[hp]);

                    l++;
                    h--;
                }
                else if(sum < nt)
                l++;
                else
                h--;
            }
            if(hp==lp)
            {
                lp++;
                hp=nums.length-1;
            }
            else
            {
                hp--;
            }
        }
    }
    
}
