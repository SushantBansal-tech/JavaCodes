import java.util.*;
public class Kthlargest {
    public static void main(String args[])
    {
        int L=-3,R=3,K=1;
        ArrayList<Integer> a=new ArrayList<>();
        for(int i=R;i>=L;i--)
        {
            if(i%2!=0)
            a.add(i);
        }
        System.out.println(a.get(K-1));
    }
    
}
