import java.util.*; 
class String3 {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        String name=sc.nextLine();
        String newname="";
        int i;
        char ch;
        for(i=0;i<name.length();i++)
       {
           ch=name.charAt(i);
           if(ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U')
           {
            newname+=(char)(ch+1);
           }
           else
           {
            newname+=ch;
           }
       }
       newname=newname.toLowerCase();
         System.out.println(newname);
    }
    
}
