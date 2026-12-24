//first line import is written for to import the bsic Scanner package
import java.util.*;

public class first_basic
{
    public static void main(String args[])
    {
        //1.basic to print something

            System.out.println("Hello World!!");
        //or
            //  \n is used to change line
            System.out.print("Hello World\n");


        //only for line change
        System.out.println();


        // 2.Pattern without loop

            //  \t is used for tab space
            System.out.println("*\t*\t*\t*\t*");
            System.out.println("*\t*\t*\t*");
            System.out.println("*\t*\t*");
            System.out.println("*\t*");
            System.out.println("*");

        //only for line change
        System.out.println();

        // 3.addition and multiplication - using variable

            int a=5;
            double b=3.4;

            double c_sum=a+b;

            double c_pro=a*b;

            System.out.println("Sum of "+a+" and "+b+" ="+c_sum);
            System.out.println("Product of "+a+" and "+b+" ="+c_pro);

        
        //only for line change
        System.out.println();



        // 4.Input in java - Area of a Circle

            float pi=3.14f;
            Scanner in=new Scanner(System.in);
            System.out.print("Enter the radius of the Circle :");
            float rad= in.nextFloat();
            float area= pi*rad*rad;

            System.out.println("The Area of the Circle is :"+area);


        //only for line change
        System.out.println();

        //5.billing

            float pencil_mrp=5.0f;
            float pen_mrp=10.0f;
            float eraser_mrp=3.0f;

            System.out.println("Enter the quantities :");
            System.out.print("Pencil :");
                int pencil_quantity=in.nextInt();
            System.out.print("Pen :");
                int pen_quantity=in.nextInt();
            System.out.print("Eraser :");
                int eraser_quantity=in.nextInt();

            double grand_total=((pencil_mrp*pencil_quantity)+(pen_mrp*pen_quantity)+(eraser_mrp*eraser_quantity))+((pencil_mrp*pencil_quantity)+(pen_mrp*pen_quantity)+(eraser_mrp*eraser_quantity))*0.18;
            
            System.out.println("The Total Billing Amount is : "+grand_total);


        //only for line change
        System.out.println();

        // 6.Odd or Even

            int n;
            System.out.println("Enter a Number :");
                n=in.nextInt();

            if(n%2==0)
                System.out.println(n+" is a EVEN number !!");
            else
                System.out.println(n+" is a ODD number !!");


        //only for line change
        System.out.println();



        // 7.Largest of 3 Number

        int a1,a2,a3;

        System.out.println("Enter Three Number :");
            a1=in.nextInt();
            a2=in.nextInt();
            a3=in.nextInt();

        if(a1>a2 && a1>a3)
            System.out.println(a1+" is greater than "+a2+" and "+a3);
        else
        if(a2>a1 && a2>a3)
            System.out.println(a2+" is greater than "+a1+" and "+a3);
        else
            System.out.println(a3+" is greater than "+a2+" and "+a1);


        //only for line change
        System.out.println();


        // 8.Income Tax Calculator

        System.out.println("Enter the Annual Income :");
            int income=in.nextInt();

        if(income<500000){
            System.out.println("Tax need to paid: "+0);
            System.out.println("After Tax Income :"+income);
        }
        else 
        if(income>500000 && income<1000000){
            System.out.println("Tax need to paid: "+(income*0.2));
            System.out.println("After Tax Income :"+(income-(income*0.2)));
        }
        else
        if(income>1000000){
            System.out.println("Tax need to paid: "+(income*0.3));
            System.out.println("After Tax Income :"+(income-(income*0.3)));
        }


        //only for line change
        System.out.println();


        // 9.ternary operator grade as per marks-KIIT edition

        
        System.out.println("Enter the Marks:");
            int marks=in.nextInt();
            
        char ch=(marks>=90 && marks<=100)?'O':(marks>=80)?'E':(marks>=70)?'A':(marks>=60)?'B':(marks>=50)?'C':(marks>=40)?'D':'F';

        if(ch=='O')
            System.out.println("O - Outstanding");
        else
        if(ch=='E')
            System.out.println("E - Excellent");
        else
        if(ch=='A')
            System.out.println("A - Very Good");
        else
        if(ch=='B')
            System.out.println("B - Good");
        else
        if(ch=='C')
            System.out.println("C - Fair");
        else
        if(ch=='D')
            System.out.println("D - Below Average");
        else
        if(ch=='F')
            System.out.println("F - Failed");
        else
            System.out.println("Exam not given by the User");



        //only for line change
        System.out.println();



        // 10.Calculator - using switch case

        int num1,num2;

        System.out.println("Enter number 1 : ");
            num1=in.nextInt();
        System.out.println("Enter number 2 : ");
            num2=in.nextInt();

        System.out.println("Enter the Operation :");

        System.out.println("Addition + \nSubtraction - \nMultiplication * \nDivide / \nModulo %\n");

        char choice=in.next().charAt(0);

        switch(choice)
        {
            case '+':
                int sum=num1+num2;
                System.out.println("The Addition of "+num1+" and "+num2+" = "+sum);
            break;

            case '-':
                int diff=num1-num2;
                System.out.println("The Subtraction of "+num1+" and "+num2+" = "+diff);
            break;

            case '*':
                int multi=num1*num2;
                System.out.println("The Multiplication of "+num1+" and "+num2+" = "+multi);
            break;

            case '/':
                int div=num1/num2;
                System.out.println("The Division of "+num1+" and "+num2+" = "+div);
            break;

            case '%':
                int rem=num1%num2;
                System.out.println("The Modulo of "+num1+" and "+num2+" = "+rem);
            break;

            default:
                System.out.println("Wrong Input !! Code Terminated");
        }


        //only for line change
        System.out.println();



        // 11.Print numbers from 1 to n -while loop

        System.out.println("Enter a Number:");
            int n1=in.nextInt();

        int i=1;
        while(i!=n1)
        {
            System.out.print(i+" ");
            i++;
        }

    
        //only for line change
        System.out.println();


        // 12.Sum of First N natural Numbers

        System.out.println("Enter a Number of Sum of Natural Numbers :");
            int N=in.nextInt();

        int j=1;
        int sum=0;
        while(i!=N)
        {
            sum=sum+i;
            i++;
        }

        System.out.println("The Sum of First N natural no.s are :"+sum);


        //only for line change
        System.out.println();


        // 13.Reverse a Number

        int num,a4,rev=0;

        System.out.println("Enter a Number for reverse:");
        num=in.nextInt();

        while(num!=0)
        {
             a4=num%10;
             rev=rev*10+a4;
             num/=10;
        }

        System.out.println("The Reversed Number is : "+rev);

        //only for line change
        System.out.println();



        // 14.Break Statement 

        int x;
        do{

            System.out.println("Enter a Number for Break Statement :");
            x=in.nextInt();

            if(x%10==0)
                break;

            System.out.println(x);


        }while(true);

        //only for line change
        System.out.println();



        // 15.Continue Statement

        boolean check=true;
        do{

            System.out.println("Enter a Number for Continue Statement :");
            x=in.nextInt();

            if(x%10==0)
            {
                check=false;
                continue;
            }

            System.out.println(x);


        }while(check);

         //only for line change
        System.out.println();


        // 16.Prime Number Check

        int primeNo;
        boolean checkPrime=true;

        System.out.println("Enter a Number to check Prime :");
        primeNo=in.nextInt();

        for(i=2;i<=Math.sqrt(primeNo);i++)
        {
            if(primeNo%i==0)
            {
                checkPrime=false;
                break;
            }
        }

        if(checkPrime==true)
        {
            System.out.println("The given number: "+primeNo+" is a PRIME number .");
        }
        else
        {
            System.out.println("The given number: "+primeNo+" is a NOT a PRIME number .");
        }




    }
}