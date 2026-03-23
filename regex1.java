import java.util.*;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class regex1 {
    public static void main(String args[])
    { 
    Pattern p=Pattern.compile(".m");
    Matcher m=p.matcher(".am");
    boolean a=m.matches();
    System.out.println(a);
    }
    
}
