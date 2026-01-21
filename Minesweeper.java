import java.util.Scanner;

public class Minesweeper {
    final static int ROWS = 10;
    final static int COLS = 10;

    public static void main (String[] args) {
        Scanner in = new Scanner(System.in);
        int[][] minefield;
        boolean[][] revealed;
        boolean lose = false;
        boolean spacesAvailable = true;
        minefield = new int[ROWS][COLS];
        revealed = new boolean[ROWS][COLS];

        //Initial Guess
        System.out.println("Enter initial guess (row, col): ");
        String input = in.nextLine();
        initialReveal(input, minefield, revealed);
        validateInput(input, minefield, revealed, in);
        drawBoard(minefield, revealed);
        
        //For debugging
        //revealAll(revealed);
        //drawBoard(minefield, revealed);

        while (spacesAvailable) {
            System.out.println("Enter guess (row, col): ");
            String playerChoice = in.nextLine();
            validateInput(playerChoice, minefield, revealed, in);
            drawBoard(minefield, revealed);
            lose = lose(minefield, revealed);
            spacesAvailable = spacesAvailable(minefield, revealed);
            if (lose) {
                break;
            }
        }

        if (lose) {
            System.out.println("You lost. Nice Try!");
            System.out.println("Full Board (9's are the mines): ");
            revealAll(revealed);
            drawBoard(minefield, revealed);
        } else {
            System.out.println("You won! Nice Work!");
            System.out.println("Full Board (9's are the mines): ");
            revealAll(revealed);
            drawBoard(minefield, revealed);
        }
    }

    public static void placeMines(int[][] minefield, int r, int c) {
        for (int i = 0; i < minefield.length; i++) {
            int bombCount = 0;
            for (int j = 0; j < minefield[0].length; j++) {
                int random = (int) (Math.random() * (6-1) + 1);
                if (random == 3 && (Math.abs(i - r) > 3 || Math.abs(j - c) > 3)) {
                    minefield[i][j] = 9;
                    bombCount++;
                }
            }
            bombCount = 0;
        }
    }

    public static void drawMinefield(int[][] minefield, boolean[][] revealed) {
        int rows = minefield.length;
        int cols = minefield[0].length;

        for (int i = 0; i < minefield.length; i++) {
            for (int j = 0; j < minefield[0].length; j++) {
                int count = 0;
                if (minefield[i][j] == 9) continue;
                for (int k = -1; k <= 1; k++) {
                    for (int l = -1; l <= 1; l++) {
                        int r = i + k;
                        int c = j + l;
                        if (r >= 0 && r < rows && c >= 0 && c < cols) {
                            if (minefield[r][c] == 9) {
                                count++;
                            }
                        }
                    }
                }
                minefield[i][j] = count;
            }
        }
    }

    public static void drawBoard(int[][] minefield, boolean[][] revealed) {
        for (int i = 0; i < minefield.length; i++) {
            for (int j = 0; j < minefield[0].length; j++) {
                if (revealed[i][j] == false) {
                    System.out.print("? ");
                } else {
                    System.out.print(""+minefield[i][j]+" ");
                }
            }
            System.out.println("");
        }
    }

    public static void validateInput(String a, int[][] minefield, boolean[][] revealed, Scanner in) {
        if (a.matches("\\d, \\d")) {
            validateSize(a, minefield, revealed, in);
        } else {
            while (a.matches("\\d, \\d") == false) {
                System.out.print("Please enter a valid input (#, #).");
                a = in.nextLine();
            }
            validateSize(a, minefield, revealed, in);
        }
    }

    public static void validateSize(String a, int[][] minefield, boolean[][] revealed, Scanner in) {
        String row = a.substring(0, 1);
        int r = Integer.parseInt(row);
        String column = a.substring(3,4);
        int c = Integer.parseInt(column);
        if (r < 0 || r > 9 || c < 0 || c > 9 || revealed[r][c] == true) {
            while (r < 0 || r > 9 || c < 0 || c > 9 || revealed[r][c] == true) {
                System.out.println("Please enter a valid input.");
                String input = in.nextLine();
                row = input.substring(0,1);
                r = Integer.parseInt(row);
                column = input.substring(3,4);
                c = Integer.parseInt(column);
            }
            revealAreaDFS(r, c, minefield, revealed);
            revealed[r][c] = true;
        }
        revealAreaDFS(r, c, minefield, revealed);
        revealed[r][c] = true;
    }

    public static boolean lose(int[][] minefield, boolean[][] revealed) {
        boolean lose = false;
        for (int i = 0; i < minefield.length; i++) {
            for (int j = 0; j < minefield[0].length; j++) {
                if (minefield[i][j] == 9 && revealed[i][j] == true) {
                    lose = true;
                }
            }
        }
        return lose;
    }

    public static boolean spacesAvailable(int[][] minefield, boolean[][] revealed) {
        boolean spacesAvailable = false;
        for (int i = 0; i < minefield.length; i++) {
            for (int j = 0; j < minefield[0].length; j++) {
                if (minefield[i][j] != 9 && revealed[i][j] == false) {
                    spacesAvailable = true;
                }
            }
        }
        return spacesAvailable;
    }

    public static void initialReveal(String a, int[][] minefield, boolean[][] revealed) {
        String row = a.substring(0, 1);
        int r = Integer.parseInt(row);
        String column = a.substring(3,4);
        int c = Integer.parseInt(column);

        placeMines(minefield, r, c);
        drawMinefield(minefield, revealed);
    }

    public static void revealAreaDFS(int r, int c, int[][] minefield, boolean[][] revealed) {
        if (r < 0 || r >= minefield.length || c < 0 || c >= minefield[0].length) return;
        if (revealed[r][c]) return;

        if (minefield[r][c] == 9) return;

        revealed[r][c] = true;

        if (minefield[r][c] != 0) return;

        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (dr == 0 && dc == 0) continue;
                revealAreaDFS(r + dr, c + dc, minefield, revealed);
            }
        }
    }

    public static void revealAll(boolean[][] revealed) {
        for (int i = 0; i < revealed.length; i++) {
            for (int j = 0; j < revealed[0].length; j++) {
                revealed[i][j] = true;
            }
        }
    }
}