import java.util.Scanner;

public class BooleanGameSolver {
    public static int solveGame(int a,int b) {
        if(a>=b)
        return a;

        

        if(a<b){
            int diff=b-a;
            if(diff>a)
            return 0;
            int dec=2*diff;
            int left=b-dec;
            int next=a-diff;
            if(left==next)
            return next;

        }
        return 0;
       
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();  // Number of test cases
        
        for (int i = 0; i < t; i++) {
            int a = scanner.nextInt();  // Length of the boolean string
            int b= scanner.nextInt();
            
            int result = solveGame(a,b);
            System.out.println(result);
        }
        
        scanner.close();
    }
}