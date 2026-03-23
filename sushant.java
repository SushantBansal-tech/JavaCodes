import java.util.ArrayList;

public class sushant {
    public static ArrayList<Integer> beautifulArray(int n) {
ArrayList<Integer> ans = new ArrayList<>();
ans.add(1);
for(int i=2;i<=n;i++){
ArrayList<Integer>temp=new ArrayList<>();
for(Integer e:ans){
if(2*e<=n)temp.add(e*2);
}
for(Integer e:ans){
if(2*e-1<=n)temp.add(e*2-1);
}
ans=temp;
}
return ans;
    
}
public static void main(String args[])
{
    ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
    ans.add(beautifulArray(4));
    ArrayList<Integer> sol=ans.get(0);
    for(int i=0;i<sol.size();i++)
    {
        System.out.print(sol.get(i)+',');
    }
}
}
