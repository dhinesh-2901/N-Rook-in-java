import java.util.*;
public class rook {
    public static void hooka(boolean[][] i,int row)
    {
        int count=0;
        if (row == i.length) {
            display(i);
            System.out.println();
            return;
}

        for (int col = 0; col < i.length; col++) {
            if (isSafe(i, row, col)) {
                i[row][col] = true;     
                hooka(i, row + 1);      
                i[row][col] = false;    
            }
        }
    }
    public static boolean isSafe(boolean[][] i,int row,int col)
    {
        int count=0;
        for(int k=0;k<i.length;k++)
        {
            if(i[row][k] && k!=col )
            {
                return false;
            }
        }
        for(int k=0;k<i.length;k++)
        {
            if(i[k][col] && k!=row )
            {
                return false;
            }
        }
        return true;
    }
    public static void display(boolean[][] i)
    {
        for(int j=0;j<i.length;j++)
        {
            for(int t=0;t<i.length;t++)
            {
                if(i[j][t])
                {
                    System.out.print("H");
                }
                else
                {
                    System.out.print("O");
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        boolean[][] a=new boolean[n][n];
        hooka(a,0);
    }    
}
