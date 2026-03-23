import java.util.*;
public class Power3 {
    public static boolean isPowerOfThree(int n) {
        while(n!=1)
        {
            if(n%3!=0)
            {
                return false;
            }
            n=n/3;
        }
        return true; 
    }
   public static void main(String args[])
   {
       System.out.println(isPowerOfThree(14348907));
   }
    
}
