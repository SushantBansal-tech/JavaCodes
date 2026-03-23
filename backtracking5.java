import java.util.*;
public class backtracking5 {
    public static boolean issafe(int suk[][],int row,int col,int digit)
    {
        for(int i=0;i<=5;i++)
        {
           if(suk[i][col]==digit)
           return false;
        }
        for(int j=0;j<=5;j++)
        {
            if(suk[row][j]==digit)
            return false;
        }
        int sr=(row/3)*3;
        int sc=(col/3)*3;
        for(int i=sr;i<sr+3;i++)
        {
            for(int j=sc;j<sc+3;j++)
            {
              if(suk[i][j]==digit)
              return false;
            }
        }
        return true;
    }
    public static boolean skudow(int suk[][],int row,int col)
    {
        if(row==6)
        return true;
         

        int nextrow=row,nextcol=col+1;
        if(col+1==6)
        {
            nextrow=row+1;
            nextcol=0;
        }
            if(suk[row][col]!=0)
            {
                 return skudow(suk,nextrow,nextcol);
                 
            }
            
        for(int digit=1;digit<=9;digit++)
        {
            if(issafe(suk,row,col,digit))
            {
                suk[row][col]=digit;
            if(skudow(suk,nextrow,nextcol))
            return true;
            }
            else
             suk[row][col]=0;
        }
        return false;
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
           int suk[][]=new int[9][9];
           for(int i=0;i<6;i++)
           {
            for(int j=0;j<6;j++)
            {
                suk[i][j]=sc.nextInt();
            }
           }
           if(skudow(suk,0,0))
           {
            
           }
            
           sc.close();
    }
}
