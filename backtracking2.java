 import java.util.*;
public class backtracking2 {
    public static void subset(String arr,int i,String ans)
    {
        if(i==arr.length())
        {  
        if(ans.length()==0)
        {
            System.out.println("null");
        }
        else
        {
            System.out.println(ans);
        }
        
        return;
    }
  // ans=ans+arr.charAt(i);
        subset(arr,i+1,ans+arr.charAt(i));
        subset(arr,i+1,ans);
        
    }
    public static void main(String args[])
    {
        String arr="246";
        subset(arr,0,"");
    }
    
}
