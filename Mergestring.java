import java.util.*;
public class Mergestring {
    public static void mergesort(StringBuilder s[],int si,int ei)
    {
        if(si>=ei)
        return ;
        int mid=(si+ei)/2;
        mergesort(s,si,mid);
        mergesort(s,mid+1,ei);
        merge(s,mid,si,ei);
    }
    public static void merge(StringBuilder s[],int mid,int si,int ei)
    {
       StringBuilder temp[]=new StringBuilder[ei-si+1]; 
        int i=si;
        int j=mid+1;
        int k=0;
        while(i<=mid&&j<=ei)
        {
            if(s[i].compareTo(s[j])<=0)
            {
               temp[k]=s[i];
               i++;
            }
            else
            {
                temp[k]=s[j];
                j++;
            }
            k++;
        }
        while(i<=mid)
        {
            temp[k++]=s[i++];
        }
        while(j<=ei)
        {
            temp[k++]=s[j++];
        }
        for(k=0,i=si;k<temp.length;k++,i++)
        {
            s[i]=temp[k];
        }
    }
    public static void main(String args[])
    {
        StringBuilder s[]=new StringBuilder[4];
       // String s[]={"sun","earth","mars","mercury"};
       for(int i=0;i<s.length;i++)
       {
        s[i]=new StringBuilder();
       }
       s[0].append("sun");
       s[1].append("earth");
       s[2].append("mars");
       s[3].append("mercury");
        mergesort(s,0,s.length-1);
        for(int i=0;i<s.length;i++)
        {
            System.out.println(s[i]);
        }
    }
    
}
