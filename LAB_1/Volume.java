import java.util.*;
public class Volume 
{
    public static void main(String args[])
    {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the Radius of the Circle");
        double rad=in.nextDouble();

        double vol=(4.0/3.0)*Math.PI*Math.pow(rad,3);

        System.out.println("The Volume of the Circle :"+vol);
    }
}
