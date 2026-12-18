import java.util.*;
public class Palindrome 
{
    public static void main(String args[])
    {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the Number :");
        int num=in.nextInt();

        int temp=num;
        int rev=0;

        while(temp!=0)
        {
            int a=temp%10;
            rev=rev*10+a;
            temp=temp/10;
        }
        
        if(num==rev)
            System.out.println("Palindrome Number!!");
        else
            System.out.println("Not a Palindrome Number");
    }
}
