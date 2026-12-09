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

        




    }
}