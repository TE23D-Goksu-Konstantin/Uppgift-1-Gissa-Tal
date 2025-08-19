import java.util.Random;
import java.util.Scanner;


public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Du ska gissa ett tal mellan 1-10, du har 3 försök");

        Random slump_gen = new Random();
        int hem_tal = slump_gen.nextInt(9)+1;

        for(int i = 0; i < 3; i++)
        {

            Scanner tal = new Scanner(System.in);
            System.out.println("Gissning "+(i+1));
            int guess = tal.nextInt();

            if(guess > hem_tal)
            {
                System.out.println("MINDRE!");
            }else if(guess < hem_tal)
            {
                System.out.println("STÖRRE!");
            }else
            {
                System.out.println("SNYGGT, DU GISSADE RÄTT");
                break;
            }
        }

    }
}
