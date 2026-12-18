import java.util.Random;
public class Dice 
{
    public static void main(String args[])
    {
        Random rand=new Random();
        int dice_out1,dice_out2,dice_out3;
        int dice_out=rand.nextInt(1,7);

        boolean roll=false;
        while(roll==false)
        {
            if(dice_out==6)
            {
            dice_out1=rand.nextInt(1,7);
            if(dice_out1==6)
            {
                dice_out2=rand.nextInt(1,7);
                    if(dice_out2==6)
                    {
                        System.out.println("You have been rolled 3 times 6 - Invalid");
                        continue;
                    }
                    else{
                        System.out.println("Dice Roll :"+dice_out+" "+dice_out1+" "+dice_out2);
                        roll=true;
                    }
            }
            else
            {
                    System.out.println("Dice Roll :"+dice_out+" "+dice_out1);
                    roll=true;
            }
            }
            else
            System.out.println("Dice Roll :"+dice_out);
            roll=true;
        }
    }
}
