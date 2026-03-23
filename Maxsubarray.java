import java.util.*;
public class Maxsubarray {
    public static void main(String args[])
    {
       
         Queue<Integer> q=new ArrayDeque<>();
          Queue<Integer> s=new ArrayDeque<>();
        int arr[]={1,2,3,1,4,5,2,3,6};
        for(int i=0;i<arr.length;i++)
        {
            q.add(arr[i]);
        }
        int max=Integer.MIN_VALUE;
        for(int i=0;i<3;i++)
        {
            max=Math.max(max,q.remove());
        }
        System.out.println(max);
        q.remove();

    }
    
}
