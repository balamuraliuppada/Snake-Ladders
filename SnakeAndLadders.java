import java.util.*;

public class SnakeAndLadders {
    public static Map<Integer, Integer> Snakes;
    public static Map<Integer, Integer> Ladders;
    public static int[] gamePlayers;
    public static int[] Board;
    static Scanner sc;

    SnakeAndLadders() {
        sc = new Scanner(System.in);
        Snakes = new HashMap<>();
        Ladders = new HashMap<>();
        Snakes.put(16, 6);
        Ladders.put(2, 22);
        Snakes.put(48, 26);
        Ladders.put(9, 30);
        Snakes.put(64, 60);
        Ladders.put(20, 38);
        Snakes.put(79, 19);
        Ladders.put(70, 91);
    }

    public static int rollDice(int currentPosition, int chance) {
        Random rand = new Random();

        int totalRoll = 0;
        int sixCount = 0;

        while (true) {
            System.out.print("Press Enter to roll the dice...");
            sc.nextLine();
            int num = rand.nextInt(6) + 1;
            System.out.println("Rolled: " + num);

            if (num == 6) {
                System.out.println("You rolled a 6! Roll again.");
                sixCount++;

                if (sixCount == 3) {
                    System.out.println("Three 6's! Back to start.");
                    return 0;
                }
            }

            totalRoll += num;

            if (num != 6) {
                break;
            }
        }

        int nextPosition = currentPosition + totalRoll;

        if (nextPosition > 100) {
            return currentPosition;
        }
        if (Ladders.containsKey(nextPosition)) {
            System.out.println("Yay! Ladder from " + nextPosition +
                    " to " + Ladders.get(nextPosition));
            return Ladders.get(nextPosition);
        }

        if (Snakes.containsKey(nextPosition)) {
            System.out.println("Oh no! Snake from " + nextPosition +
                    " to " + Snakes.get(nextPosition));
            return Snakes.get(nextPosition);
        }
        System.out.println("Moved to: " + nextPosition);
        return nextPosition;
    }

    public static void play(int players) {
        gamePlayers = new int[players];
        boolean gameWon = false;
        while (!gameWon) {
            for (int i = 0; i < players; i++) {
                System.out.println();
                System.out.println("Player " + (i + 1) + "'s turn.");
                gamePlayers[i] = rollDice(gamePlayers[i], 0);
                System.out.println("Player " + (i + 1) + " is now on square " + gamePlayers[i]);
                if (gamePlayers[i] == 100) {
                    System.out.println("Hurray! Player " + (i + 1) + " wins!");
                    gameWon = true;
                    break;
                }

            }
        }
    }

    public static void main(String[] args) {
        SnakeAndLadders game = new SnakeAndLadders();
        System.out.println("Welcome to Snake and Ladders!");
        System.out.print("How many players? : ");
        int players = sc.nextInt();
        game.play(players);
    }
}