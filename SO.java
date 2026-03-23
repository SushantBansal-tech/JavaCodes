class SO {
    public static void  spiralOrder(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;
        int sr=0;
        int er=m-1;
        int sa=0;
        int ec=n-1;
        while(sr<=er&&sa<=ec)
        {
            for(int j=sa;j<=ec;j++)
            {
                System.out.print(matrix[sr][j]);
            }
            for(int i=sr+1;i<=er;i++)
            {
                System.out.print(matrix[i][ec]);
            }
            for(int j=ec-1;j>=0;j--)
            {
                if(sa==ec)
                return ;
                System.out.print(matrix[er][j]);
            }
            for(int i=er-1;i>=sr+1;i--)
            {
                System.out.print(matrix[i][sa]);
            }
            sr++;
            er--;
            sa++;
            ec--;
        }
    }
        public static void main(String args[])
        {
            int matrix[][]={{1,2,3},{4,5,6},{7,8,9}};
            spiralOrder(matrix);
        }
    
}