
/**
 * @author (Korbin Awender)
 * @version (2/27/2026)
 */
import java.io.*;
import java.util.*;

public class BowlingManager {

    public static void main(String[] args) {
        ArrayList<Bowler> bowlers = new ArrayList<>();

    try {
        Scanner fileScan = new Scanner(new File("scores.txt"));
        fileScan.useDelimiter("\\s*,\\s*");

        while (fileScan.hasNextInt()) {
        int num = fileScan.nextInt();
        int s1 = fileScan.nextInt();
        int s2 = fileScan.nextInt();
        int s3 = fileScan.nextInt();

        bowlers.add(new Bowler(num, s1, s2, s3));
        }

        fileScan.close();
    }
    catch (Exception e) {
    System.out.println("Error: " + e);
    }

    Scanner input = new Scanner(System.in);
    int choice;

    do {
        System.out.println("\nBowling League Reports");
        System.out.println("1. Display file information");
        System.out.println("2. Display information + average score");
        System.out.println("3. Display information + team totals");
        System.out.println("4. Exit");
        System.out.print("Enter choice: ");
        choice = input.nextInt();

        switch (choice) {
        case 1:
        for (Bowler b : bowlers) {
            System.out.println("Bowler " + b.getBowlerNumber() +
            ": " + b.getScore1() + ", " + b.getScore2() + ", " + b.getScore3());
        }
        break;

        case 2:
        for (Bowler b : bowlers) {
            System.out.println("Bowler " + b.getBowlerNumber() +
            ": " + b.getScore1() + ", " + b.getScore2() + ", " + b.getScore3() +
            " | Average: " + String.format("%.2f", b.getAverage()));
        }
        break;

        case 3:
        int game1Total = 0, game2Total = 0, game3Total = 0, grandTotal = 0;

        for (Bowler b : bowlers) {
            game1Total += b.getScore1();
            game2Total += b.getScore2();
            game3Total += b.getScore3();
            grandTotal += b.getSeriesTotal();
        }

        System.out.println("Team Game 1 Total: " + game1Total);
        System.out.println("Team Game 2 Total: " + game2Total);
        System.out.println("Team Game 3 Total: " + game3Total);
        System.out.println("Team Series Total: " + grandTotal);
        break;

        case 4:
        System.out.println("Exiting program...");
                    break;

        default:
        System.out.println("Invalid choice.");
        }

    } while (choice != 4);
    }
}
