import java.util.*;
public class RandomStory {
    public static void main(String args[]) {
        Scanner in = new Scanner(System.in);

        System.out.println("=== Space Story Generator ===");

        System.out.print("Enter a name: ");
        String name = in.nextLine();

        System.out.print("Enter a color: ");
        String color = in.nextLine();

        System.out.print("Enter a planet: ");
        String planet = in.nextLine();

        System.out.print("Enter a verb ending in -ing: ");
        String verb = in.nextLine();

        System.out.print("Enter a food: ");
        String food = in.nextLine();

        System.out.print("Enter a sound effect (e.g., Boom!, Zap!): ");
        String sound = in.nextLine();

        System.out.println("\nHere is your story:\n");
        System.out.println("Captain " + name + " flew a " + color + " spaceship to " + planet + ".");
        System.out.println("While " + verb + " on the surface, a friendly alien offered them some " + food + ".");
        System.out.println(sound + " Suddenly, the alien started dancing and gave Captain " + name + " the keys to the galaxy!");
    }
}
