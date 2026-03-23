import java.util.*;
public class trappingrainwater {
    public static int trap(int heigth[])
    {
        int wl,tp=0;
        int leftmax[]=new int[heigth.length];
        int rigthmax[]=new int[heigth.length];
        leftmax[0]=heigth[0];
        for(int i=1;i<heigth.length;i++)
        {
            leftmax[i]=Math.max(heigth[i],leftmax[i-1]);
        }
        rigthmax[heigth.length-1]=heigth[heigth.length-1];
        for(int i=heigth.length-2;i>=0;i--)
        {
            rigthmax[i]=Math.max(heigth[i],rigthmax[i+1]);
        }
        for(int i=0;i<heigth.length;i++)
        {
              wl=Math.min(leftmax[i],rigthmax[i]);
             if(wl-heigth[i]>0)
             {
                tp+=wl-heigth[i];
             }
        }
        return tp;
    }
    public static void main(String args[])
    {
        int heigth[]={1,8,6,2,5,4,8,3,7};
        int tp=trap(heigth);
        System.out.println(tp);
    }
    
}
