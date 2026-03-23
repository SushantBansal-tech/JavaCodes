import java.util.*;
public class FRactionalKnapsck {
    public static void main(String args[])
    {
        int val[]={60,28,20,24};
        int weight[]={10,7,4,2};
        int W=11;
        double ratio[][]=new double[val.length][2];
         
        for(int i=0;i<val.length;i++)
        {
            ratio[i][0]=i;
            ratio[i][1]=val[i]/(double)weight[i];
        }
         
        Arrays.sort(ratio,Comparator.comparingDouble(o->o[1]));
        int cap=W;
        int finalval=0;

        for(int i=val.length-1;i>=0;i--)
        {
            int idx=(int)ratio[i][0];
            if(cap>=weight[idx])
            {
                finalval+=val[idx];
                cap-=weight[idx];
            }
            else
            {
                finalval+=cap*ratio[i][1];
                cap=0;
                break;
            }
        }
        System.out.println(finalval);
    }
    
}
