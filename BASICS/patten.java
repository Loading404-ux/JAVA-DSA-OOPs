import java.util.*;
public class patten 
{
    public static void main(String args[])
    {
        Scanner in=new Scanner(System.in);

        int i,j;


        // 1.Normal Star pattern

        int n1;
        System.out.print("Enter the Number of Lines for Normal Star Pattern:");
        n1=in.nextInt();

        for(i=1;i<=n1;i++)
        {
            for(j=1;j<=i;j++)
            {
                System.out.print("*\t");
            }
            System.out.println();
        }

        // only line change
        System.out.println();


        // 2.Inverted Star Pattern

        int n2;
        System.out.print("Enter the Number of Lines for Inverted Star Pattern:");
        n2=in.nextInt();


        for(i=1;i<=n2;i++)
        {
            for(j=1;j<=n2+1-i;j++)
            {
                System.out.print("*\t");
            }
            System.out.println();
        }


         // only line change
        System.out.println();


        // 3.Half Pyramd Pattern

        int n3;
        System.out.print("Enter the Number of Lines for HALF PYRAMD Pattern:");
        n3=in.nextInt();


        for(i=1;i<=n3;i++)
        {
            for(j=1;j<=i;j++)
            {
                System.out.print(j+"\t");
            }
            System.out.println();
        }


        // only line change
        System.out.println();


        // 4.Character Pattern

        char ch='A';
        int n4;
        System.out.print("Enter the Number of Lines for Character Pattern:");
        n4=in.nextInt();

        for(i=1;i<=n4;i++)
        {
            for(j=1;j<=i;j++)
            {
                System.out.print(ch+"\t");
                ch++;
            }
            System.out.println();

        }

        // only line change
        System.out.println();


        // 5.Hollow Rectangle

        int n5;
        System.out.print("Enter the Number of Lines for HOLLOW RECTANGLE Pattern:");
        n5=in.nextInt();

        for(i=1;i<=n5;i++)
        {
            if(i==1||i==n5)
                System.out.println("*****");
            else
                System.out.println("*   *");
        }

        // only line change
        System.out.println();


        // 6.INVERTED & ROTATED HALF-PYRAMID pattern

        int n6,k;
        System.out.print("Enter the Number of Lines for INVERTED & ROTATED HALF-PYRAMID Pattern:");
        n6=in.nextInt();

        for(i=1;i<=n6;i++)
        {
            for(j=n6-i;j>=1;j--)
                System.out.print(" ");

            for(k=1;k<=i;k++)
                System.out.print("*");


            System.out.println();
        }

        // only line change
        System.out.println();

        // 7.INVERTED HALF-PYRAMID

        int n7;
        System.out.print("Enter the Number of Lines for INVERTED HALF-PYRAMID Pattern:");
        n7=in.nextInt();

        for(i=1;i<=n7;i++)
        {
            for(j=1;j<=n7-i+1;j++)
                System.out.print(j+" ");


            System.out.println();
        }


        // only line change
        System.out.println();

        // 8.FLOYD'S Triangle 

        int n8,c=1;
        System.out.print("Enter the Number of Lines for FLOYD'S Triangle Pattern:");
        n8=in.nextInt();

        for(i=1;i<=n8;i++)
        {
            for(j=1;j<=i;j++)
            {
                System.out.print(c+" ");
                c++;
            }
            System.out.println();
        }

        // only line change
        System.out.println();

        // 9.0-1 Triangle  -> Even / Odd Logic

        int n9;
        System.out.print("Enter the Number of Lines for 0-1 Triangle Pattern:");
        n9=in.nextInt();

        for(i=1;i<=n9;i++)
        {
            if(i%2!=0)
            {
                for(j=1;j<=i;j++)
                {
                    if(j%2!=0)
                        System.out.print("1 ");
                    else
                        System.out.print("0 ");
                }
            }
            else
            {
                for(j=1;j<=i;j++)
                {
                    if(j%2!=0)
                        System.out.print("0 ");
                    else
                        System.out.print("1 ");
                }
            }

            System.out.println();
        }



        // only line change
        System.out.println();


        // 10. BUTTERFLY pattern

        // 11.SOLID RHOMBUS pattern

        // 12.SOLID RHOMBUS pattern

        // 13.DIAMOND pattern

        // 14.NUMBER PYRAMID pattern

        // 15.PALINDROMIC Pattern with Numbers pattern
    }

}
