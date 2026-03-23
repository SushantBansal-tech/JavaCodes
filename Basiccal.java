import java.util.*;
public class Basiccal {
     static Stack<Integer> n=new Stack<>();
      static  Stack<Character> b=new Stack<>();
       static Stack<Character> op=new Stack<>();
    public static void main(String args[])
    {
        // Stack<Integer> n=new Stack<>();
        // Stack<Character> b=new Stack<>();
        // Stack<Character> op=new Stack<>();
        String s= "";
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(ch=='(')
            {
                b.push(ch);
            }
            else if(ch==')' && b.peek()=='(')
            {
                calculate();
                b.pop();
            }
            else if(ch=='+' || ch=='-')
            {
                op.push(ch);
            }
            else if(ch==' ')
            continue;
            else
            {
                int d=0;
                d=d*10+Character.getNumericValue(s.charAt(i));
                while(i+1<s.length() &&(s.charAt(i+1)>=48 && s.charAt(i+1)<=57))
                {
                    i++;
                    d=d*10+Character.getNumericValue(s.charAt(i));
                }
                n.push(d);
            }
            
        }
        if(n.size()!=1)
        calculate();

        System.out.println(n.pop());
    }

    public static void calculate()
    {
        while(n.size()!=1)
        {
            int x=n.pop();
            int y=n.pop();
            char c=op.pop();
            char ca='@';
            if(op.size()>0)
             ca=op.peek();
            if(c=='+')
            {
                if(ca=='-')
               { n.push((-y+x));
                op.pop();
                op.push('+');
            }
                else
                n.push(y+x);
            }
            else
            {
                if(ca=='-')
               {n.push((-y-x));
                op.pop();
                op.push('+');
            }
                else
                n.push(y-x);
            }
       }
   }
    
}
