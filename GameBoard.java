
import java.util.ArrayList;
import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class GameBoard {

    private static final int SIZE = 6;
    private static final char WATER = '~';
    private static final char HIT = 'H';
    private static final char MISS = 'M';

    private final char[][] board = new char[SIZE][SIZE];
    private final Ship[][] shipPositions = new Ship[SIZE][SIZE];
    private final ArrayList<Ship> ships = new ArrayList<>();
    private final Scanner sc = new Scanner(System.in);

    // Initialize the board
    public void initializeBoard() {
        for (char[] row : board) {
            Arrays.fill(row, WATER);
        }
    }

    // Place ships on the board
    public void placeShips() {
        ships.clear();
        for (Ship[] row : shipPositions) {
            Arrays.fill(row, null);
        }

        Ship boat = new Ship("Boat", 1);
        Ship ship = new Ship("Ship", 3);
        Ship submarine = new Ship("Submarine", 2);

        ships.add(boat);
        ships.add(ship);
        ships.add(submarine);

        // Boat
        shipPositions[0][0] = boat;

        // Ship
        shipPositions[1][0] = ship;
        shipPositions[1][1] = ship;
        shipPositions[1][2] = ship;

        // Submarine
        shipPositions[2][0] = submarine;
        shipPositions[2][1] = submarine;
    }

    // Display the board
    public void displayBoard() {

        StringBuilder output = new StringBuilder("\n   1  2  3  4  5  6\n");
        for (int i = 0; i < SIZE; i++) {
            output.append((char) ('A' + i)).append("  ");
            for (int j = 0; j < SIZE; j++) {
                output.append(board[i][j]).append("  ");
            }
            output.append('\n');
        }
        System.out.print(output);
    }

    // Get player input and fire a shot
    public void fireShot() {

        System.out.print("Enter row (A-F): ");
        String rowInput = sc.next().trim().toUpperCase();

        System.out.print("Enter column (1-6): ");
        int columnInput;

        try {
            columnInput = sc.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Invalid column! Enter a number.");
            sc.nextLine();
            return;
        }

        if (rowInput.length() != 1 ||
            rowInput.charAt(0) < 'A' ||
            rowInput.charAt(0) > 'F' ||
            columnInput < 1 || columnInput > SIZE) {

            System.out.println("Invalid position! Try again.");
            return;
        }

        int row = rowInput.charAt(0) - 'A';
        int col = columnInput - 1;

        if (board[row][col] == HIT || board[row][col] == MISS) {
            System.out.println("You already selected this position!");
            return;
        }

        if (shipPositions[row][col] != null) {
            Ship selectedShip = shipPositions[row][col];
            board[row][col] = HIT;
            selectedShip.takeHit();

            System.out.println("HIT! You found a ship!");

            if (selectedShip.isSunk()) {
                System.out.println(selectedShip.getShipName() + " is destroyed!");
            }

        } else {
            board[row][col] = MISS;
            System.out.println("MISS! No ship here.");
        }
    }

    // Check whether all ships are destroyed
    public boolean isGameOver() {

        for (Ship ship : ships) {
            if (!ship.isSunk()) {
                return false;
            }
        }

        return true;
    }

    // Start the game
    public void playGame() {

        initializeBoard();
        placeShips();

        System.out.println("===== BATTLESHIP GAME =====");
        System.out.println("Find and destroy all the ships!");
        System.out.println("H = Hit | M = Miss | ~ = Unknown");

        while (!isGameOver()) {

            displayBoard();
            fireShot();

        }

        displayBoard();

        System.out.println("\nCongratulations!");
        System.out.println("You destroyed all the ships!");
        System.out.println("GAME OVER!");
    }
}
