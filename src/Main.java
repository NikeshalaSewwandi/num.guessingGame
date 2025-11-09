import java.util.Scanner;
import java.util.Random;

public class Main {

    //NUMBER GUESSING GAME

    public static void main(String[] args){

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);


        int guess;
        int attempt = 0;
        int min;
        int max;


        System.out.println();
        System.out.println("----------------Number Guessing Game----------------");
        System.out.println("Enter the range that you want to guess a number ;");
        System.out.print("                 Minimum value: ");
        min = scanner.nextInt();
        System.out.print("                 Maximum value: ");
        max = scanner.nextInt();

        int randomNumber = random.nextInt(min, max+1);

        System.out.println("----------------------------------------------------");

        do{
            System.out.print("Enter the number:");
            guess = scanner.nextInt();


            if(guess < randomNumber){
                System.out.println("TOO LOW! try again");
                attempt++;
            }
            else if(guess > randomNumber){
                System.out.println("TOO HIGH! try again");
                attempt++;
            }
            else{
                System.out.println();
                System.out.println("CORRECT! The number was " + randomNumber);
                System.out.printf("No of attempts :%d \n",attempt+1);
            }
        }while(guess != randomNumber);

        System.out.println("----------------------------------------------------");
        System.out.println("Congratulations! You WON ");
        System.out.println("----------------------------------------------------");
    }
}
