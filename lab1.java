import java.util.Scanner;
class lab1
{
    public static void main(String args[])
    {   int m,n,p,q,i,j;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of rows and colum for first matrix:");
        p=sc.nextInt();
        q=sc.nextInt();
        System.out.println("Enter number of rows and colum for second matrix:");
        m=sc.nextInt();
        n=sc.nextInt();
        int a[][]=new int[p][q];
        int b[][]=new int[m][n];
        int c[][]=new int[p][n];
        System.out.println("Enter elements of first matrix:");
        for(i=0;i<p;i++)
        {
            for(j=0;j<q;j++)
            {
                a[i][j]=sc.nextInt();
            }
        }
        System.out.println("Enter the elements of second matrix:");
        for(i=0;i<m;i++)
        {
            for(j=0;j<n;j++)
            {
                b[i][j]=sc.nextInt();
            }
        }
        if(p==m&&q==n)
        {
            for(i=0;i<p;i++)
            {
                for(j=0;j<n;j++)
                {
                    c[i][j]=a[i][j]+b[i][j];

                }

            }
            System.out.println("matrix after addition:");
            for(i=0;i<p;i++)
            {
                for(j=0;j<n;j++)
                {
                    System.out.print(c[i][j] + " ");
                }
                System.out.println();
            }
        }
        else
        
        {
            System.out.println("Matrix addition not possible");
            System.out.println("Try again");
        }
        
    }
}