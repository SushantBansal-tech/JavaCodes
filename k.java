import java.util.*;
class k {
    public static int maxArea(int height[]) {
        int leftmax[]=new int[height.length];
        leftmax[0]=height[0];
        for(int i=1;i<height.length;i++)
        {
            leftmax[i]=Math.max(height[i],height[i-1]);
        }
        int rigthmax[]=new int[height.length];
        rigthmax[height.length-1]=height[height.length-1];
        for(int i=height.length-2;i>=0;i--)
        {
            rigthmax[i]=Math.max(height[i],height[i+1]);
        }
        int tp=0,wl;
        for(int i=0;i<height.length;i++)
        {
            wl=Math.min(leftmax[i],rigthmax[i]);
            if((wl-height[i])>0)
            tp+=wl-height[i];
        }
        return tp;
        
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int height[]=new int[n];
        for(int i=0;i<n;i++)
        {
            height[i]=sc.nextInt();
        }
           int tp=maxArea(height);
           System.out.println(tp);
            sc.close();
    }
}