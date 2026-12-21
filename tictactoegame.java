import java.util.Random;
import java.util.Scanner;
public class tictactoegame {
    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        String s1 = "1", s2 = "2", s3 = "3";
        String s4 = "4", s5 = "5", s6 = "6";
        String s7 = "7", s8 = "8", s9 = "9";

        String turn = "X"; // 

        for (int i = 1; i <= 9; i++) {
        
            System.out.println("" + s1 + " | " + s2 + " | " + s3);
            System.out.println("---------");
            System.out.println(s4 + " | " + s5 + " | " + s6);
            System.out.println("---------");
            System.out.println(s7 + " | " + s8 + " | " + s9);

            int choice;
            if (turn.equals("X")) {
                System.out.print("\nYour turn (1-9): ");
                choice = sc.nextInt();
            } else {
                choice = rand.nextInt(9) + 1; 
                System.out.println("\nComputer picked: " + choice);
            }

            
            if (choice == 1 && s1.equals("1")) s1 = turn;
            else if (choice == 2 && s2.equals("2")) s2 = turn;
            else if (choice == 3 && s3.equals("3")) s3 = turn;
            else if (choice == 4 && s4.equals("4")) s4 = turn;
            else if (choice == 5 && s5.equals("5")) s5 = turn;
            else if (choice == 6 && s6.equals("6")) s6 = turn;
            else if (choice == 7 && s7.equals("7")) s7 = turn;
            else if (choice == 8 && s8.equals("8")) s8 = turn;
            else if (choice == 9 && s9.equals("9")) s9 = turn;
            else {
                if (turn.equals("X")) System.out.println("Spot taken! Try again.");
                i--;
                continue;
            }

            
            if ((s1.equals(s2) && s2.equals(s3)) || (s4.equals(s5) && s5.equals(s6)) ||
                (s7.equals(s8) && s8.equals(s9)) || (s1.equals(s4) && s4.equals(s7)) ||
                (s2.equals(s5) && s5.equals(s8)) || (s3.equals(s6) && s6.equals(s9)) ||
                (s1.equals(s5) && s5.equals(s9)) || (s3.equals(s5) && s5.equals(s7))) {
                System.out.println("\n" + turn + " Wins!");
                return;
            }

        
            if (turn.equals("X")) turn = "O";
            else turn = "X";
        }

        System.out.println("It's a Draw!");
    }
}

    

