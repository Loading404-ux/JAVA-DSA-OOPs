
import java.util.*;
public class Distance {
    public static void main(String args[]) 
    {
       
        Scanner in = new Scanner(System.in);

        
        System.out.print("Enter x1: ");
        double x1 = in.nextDouble();
        System.out.print("Enter y1: ");
        double y1 = in.nextDouble();

        
        System.out.print("Enter x2: ");
        double x2 = in.nextDouble();
        System.out.print("Enter y2: ");
        double y2 = in.nextDouble();

        
        double distance = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));

       
        System.out.println("The distance between the two points is: " + distance);

        
    }
}
