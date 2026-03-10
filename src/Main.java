//make a program that play rock paper scissor against the user:
//1. input to the user's choice;
//2. code get one too;
//3. compare: win, lose or draw;
//4. repeat or exit.

import java.util.Scanner;
import java.util.Random;
import java.util.Map;

public class Main {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int gesture = 0;

        Map<Integer, String> choices = Map.of(
                1, "Paper",
                2,"Rock",
                3, "Scissor"
        );

        System.out.println("Let's play a game!");
        while (gesture != 4) {
            System.out.println("Choose one typing the number of it:\n1. Paper\n2. Rock\n3. Scissor\n4. Exit");
            gesture = scanner.nextInt();

            int cpuGesture = random.nextInt(3);
            cpuGesture++;

            int result = (gesture - cpuGesture + 3) % 3;

            if (gesture == 4) {
                System.out.println("Thanks!");

            } else if (result == 2) {
                System.out.println("You lose!");
                System.out.println(choices.get(gesture) + " vs " + choices.get(cpuGesture));

            } else if (result == 0) {
                System.out.println("Draw!");
                System.out.println(choices.get(gesture) + " vs " + choices.get(cpuGesture));

            } else if (result == 1) {
                System.out.println("You win!");
                System.out.println(choices.get(gesture) + " vs " + choices.get(cpuGesture));
            }
        }
    }
}