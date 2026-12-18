import java.util.*;
public class ElectricityBill 
{
    public static void main(String[] args) 
    {
        Scanner in=new Scanner(System.in);
        System.out.print("Enter the number of electricity units consumed: ");
        int units =in.nextInt();

        double bill=0;
        if (units<0) {
            System.out.println("Invalid Input");
        } else {
            if (units<=100) {
                bill=units*2;
            } else {
                if (units <= 200) {
                    bill=units*3;
                } else {
                    if (units<=300) {
                        bill=units*5;
                    } else {
                        bill=units*7;
                    }
                }
            }
            System.out.println("Total Electricity Bill: "+bill);
        }

    }
}
