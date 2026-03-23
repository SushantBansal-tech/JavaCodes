import java.util.*;
public class bactraking6 {
    public static int gridways(int i,int j,int n,int m)
    {
        if(i==n-1&&j==m-1)
        {
            return 1;
        }
        else if(i==n||j==n||i==-1||j==-1)
        {
            return 0;
        }
        int w1=gridways(i+1,j,n,m);
        int w2=gridways(i,j+1,n,m);
        int w3=gridways(i-1,j,n,m);
        int w4=gridways(i,j-1,n,m);
        return w1+w2+w3+w4;

    }
    public static void main(String args[])
    {
        int n=3,m=3;
        System.out.println(gridways(0,0,n,m));
    }
    
}
