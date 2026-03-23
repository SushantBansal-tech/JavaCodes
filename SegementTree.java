import java.util.*;
public class SegementTree {
    static int tree[];
    public static void init(int n){
        tree=new int[4*n];
    }
    public int construct(int arr[],int i,int s,int e){
        if(s==e){
            tree[i]=arr[s];
            return arr[s];
        }

        int mid=(s+e)/2;
        construct(arr,2*i+1,s,mid);
        construct(arr,2*i+2,mid+1,e);
        tree[i]=tree[2*i+1]+tree[2*i+2];
        return tree[i];
    }
    public int getsumutil(int i,int si,int sj,int qi,int qj){
        if(si>qj || qi>sj)
        return 0;

        if(si>=qi && sj<=qj)
        return tree[i];

        else{
            int mid=(si+sj)/2;
            return getsumutil(2*i+1,si,mid,qi,qj)+getsumutil(2*i+2,mid+1,sj,qi,qj);
        }
    }
    public int getsum(int arr[],int qi,int qj){
        return getsumutil(0,0,arr.length-1,qi,qj);
    }

    public void update(int arr[],int idx,int newval){
        int n=arr.length;
        int diff=newval-arr[idx];
        arr[idx]=newval;
    }
    public void  updateutil(int i,int si,int sj,int idx,int diff){
        if(idx>sj || idx<si){
            return ;
        }

       tree[i]+=diff;
       if(si!=sj){
        int mid=(si+sj)/2;
        updateutil(2*i+1,si,mid,idx,diff);
        updateutil(2*i+2,mid+1,sj,idx,diff);

       }
    }
    public static void main(String args[]){

    }
    
}
