import java.util.*;
public class CeaserCyfer {
    public static void main(String[] args) {
        String s="ITDEPARTMENT";
        StringBuilder sb=new StringBuilder("");
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            int idx=((ch-'A')+3)%26;
            char ch1=(char)(65+idx);
            sb.append(ch1);
        }
        System.out.println("Encrypted Form :"+sb.toString());
        StringBuilder sb1=new StringBuilder("");
        for(int i=0;i<s.length();i++){
            char ch=sb.charAt(i);
            int idx=((ch-'A')-3)%26;
            char ch1=(char)(65+idx);
            sb1.append(ch1);
        }
        System.out.println("Decrypted Form :"+sb1.toString());
    }
    
}
