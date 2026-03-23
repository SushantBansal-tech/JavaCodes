import java.util.*;
public class Calc {
    public static void main(String args[])
    {
      Scanner sc=new Scanner(System.in);
      int a=sc.nextInt();
      int b=sc.nextInt();
      System.out.println("Addition of two number is:" +  (a+b));
      System.out.println("Subtraction of two number is:" +  (a-b));
      System.out.println("multiply of two number is:" +  (a*b));
      System.out.println("Division of two number is:" +  (a/b));
      sc.close();
    }
    
}
