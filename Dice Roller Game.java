import java.util.Random;
import java.util.Scanner;

public class DiceRollerGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        String choice;

        System.out.println("🎲 Welcome to the Dice Roller Game! 🎲");

        do {
            System.out.print("Press Enter to roll the dice...");
            scanner.nextLine();

            int dice1 = random.nextInt(6) + 1; // generates number between 1–6
            int dice2 = random.nextInt(6) + 1;

            System.out.println("You rolled:");
            System.out.println("Die 1: " + dice1);
            System.out.println("Die 2: " + dice2);

            int total = dice1 + dice2;
            System.out.println("Total: " + total);

            // Optional: small result message
            if (total == 7 || total == 11) {
                System.out.println("🎉 Lucky roll! You win!");
            } else if (total == 2 || total == 12) {
                System.out.println("💀 Snake eyes! You lose!");
            } else {
                System.out.println("🙂 Try again!");
            }

            System.out.print("\nDo you want to roll again? (y/n): ");
            choice = scanner.nextLine();

        } while (choice.equalsIgnoreCase("y"));

        System.out.println("Thanks for playing! Goodbye 👋");
        scanner.close();
    }
}
