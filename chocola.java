import java.util.*;
public class chocola {
    public static void main(String args[])
    {
        Integer vercost[]={2,1,3,1,4};
        Integer horcost[]={4,1,2};
        Arrays.sort(vercost,Collections.reverseOrder());
        Arrays.sort(horcost,Collections.reverseOrder());
        int v=0,h=0,vp=1,hp=1;
        int cost=0;
        while(v<vercost.length && h<horcost.length)
        {
             if(vercost[v]>=horcost[h])
             {
                cost+=vercost[v]*hp;
                vp++;
                v++;
             }
             else
             {
                cost+=horcost[h]*vp;
                hp++;
                h++;
             }
        }
        while(v<vercost.length)
        {
            cost+=vercost[v]*hp;
                vp++;
                v++;
        }
        while(h<horcost.length)
        {
            cost+=horcost[h]*vp;
                hp++;
                h++;
        }
        System.out.println(cost);
    }
    
}
