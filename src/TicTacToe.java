import java.util.ArrayList;
import java.util.Scanner;

public class TicTacToe
{
    private static final int ROW = 3;
    private static final int COL = 3;
    private static String board[][] = new String[ROW][COL];

    static String player = "X";
    /*{
        board[0][0] = " ";
        board[0][1] = " ";
        board[0][2] = " ";
        board[1][0] = " ";
        board[1][1] = " ";
        board[1][2] = " ";
        board[2][0] = " ";
        board[2][1] = " ";
        board[2][2] = " ";
    }*/

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int playerCount = 1;
        boolean newMatch = true;

        boolean begin = SafeInput.getYNConfirm(in, "Welcome to TicTacToe, are you ready to begin? (Y/N): ");
        while (begin)
        {

            int rowMove = SafeInput.getRangedInt(in, "Please enter a row position (1-3): ", 0, 2) - 1;
            int colMove = SafeInput.getRangedInt(in, "Please enter a column position (1-3): ", 0, 2) - 1;
            //boolean yesNo = SafeInput.getYNConfirm(in, "Is this the correct position: [" + rowMove + "][" + colMove + "]?: ");
            playerCount++;
            display();
            //boolean isValidMove = TicTacToe.isValidMove(rowMove, colMove);
            //String displayBoard = TicTacToe.display();

            if (playerCount % 2 == 0)
            {
                player = "X";

            }
            else
            {
                player = "O";
            }

            board[rowMove][colMove] = player;

        }
        begin = SafeInput.getYNConfirm(in, "Would you like to play again? (Y/N): ");

        if (!begin)
        {
            System.exit(0);
        }
    }
       /* -create an empty tic tac toe board, 3 rows, 3 column
       - create a tic tac toe that keeps track of xs and os and each
       of the 9 elements will have an x, o, or a blank in it.
       -You will cycle back and forth from player X and player O
        -ask user to give a 1, 2, or 3
                -check to see if there is a win or a tie
                -stop the game if somebody wins

        */
    // sets all the board elements to a space
    // opportunity for for loop inside of for loop
    /*private static void clearBoard()
    {
        {
            System.out.println("Would you like to play again? (Yes or No)");
            //Accept input

        }
        else if(TicTacToe.isColWin("Yes") == true);
        {

        }
        else if (TicTacToe.isDiagnalWin("Yes") == true);
        {

        }
        else
        {

        }
    }

    // shows the Tic Tac Toe game used as part of the prompt for the users move choice…
    // prints/displays board, come back to it after each move and display it
   */
    private static void display() {
        Scanner in = new Scanner(System.in);

//If player = O, use switch case//
        String[][] board =
                {
                        {" ", " ", " "},
                        {" ", " ", " "},
                        {" ", " ", " "},

                };
        String searchedValue;
        int pos = 0;
        int count = 0;
        searchedValue = board[0][0];

        for (int i = 0; i < ROW; i++) {

            for (int j = 0; j < COL; j++)
            {
                if (player != searchedValue)
                {
                    System.out.println(player);
                    count++;
                }
                else
                {
                    pos++;
                }
                    if (count >= 3)
                    {
                        System.out.println("¦¯¯¯¯¦¯¯¯¯¦¯¯¯¯¦");
                        System.out.print("¦ " +player+ " ¦");
                        System.out.print(" " + board[0][1] + "  ¦");
                        System.out.println(" " + board[0][2] + "  ¦ ");
                        System.out.println("¦¯¯¯¯¦¯¯¯¯¦¯¯¯¯¦");
                        System.out.print("¦ " + board[1][0] + "  ¦");
                        System.out.print(" " + board[1][1] + "  ¦");
                        System.out.println(" " + board[1][2] + "  ¦ ");
                        System.out.println("¦¯¯¯¯¦¯¯¯¯¦¯¯¯¯¦");
                        System.out.print("¦ " + board[2][0] + "  ¦");
                        System.out.print(" " + board[2][1] + "  ¦");
                        System.out.println(" " + board[2][2] + "  ¦ ");
                        System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");

                    } else {
                        //Create method for the board layout so it doesn't look shitty
                        System.out.println("¦¯¯¯¯¦¯¯¯¯¦¯¯¯¯¦");
                        System.out.print("¦ " + board[0][0] + "  ¦");
                        System.out.print(" " + board[0][1] + "  ¦");
                        System.out.println(" " + board[0][2] + "  ¦ ");
                        System.out.println("¦¯¯¯¯¦¯¯¯¯¦¯¯¯¯¦");
                        System.out.print("¦ " + board[1][0] + "  ¦");
                        System.out.print(" " + board[1][1] + "  ¦");
                        System.out.println(" " + board[1][2] + "  ¦ ");
                        System.out.println("¦¯¯¯¯¦¯¯¯¯¦¯¯¯¯¦");
                        System.out.print("¦ " + board[2][0] + "  ¦");
                        System.out.print(" " + board[2][1] + "  ¦");
                        System.out.println(" " + board[2][2] + "  ¦ ");
                        System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");
                    }
                    //board[i][j] = board[ROW][COL];
                /*
                    System.out.println("¦¯¯¯¯¦¯¯¯¯¦¯¯¯¯¦");
                    System.out.print("¦ " + board[0][0] + "  ¦");
                    System.out.print(" " + board[0][1] + "  ¦");
                    System.out.println(" " + board[0][2] + "  ¦ ");
                    System.out.println("¦¯¯¯¯¦¯¯¯¯¦¯¯¯¯¦");
                    System.out.print("¦ " + board[1][0] + "  ¦");
                    System.out.print(" " + board[1][1] + "  ¦");
                    System.out.println(" " + board[1][2] + "  ¦ ");
                    System.out.println("¦¯¯¯¯¦¯¯¯¯¦¯¯¯¯¦");
                    System.out.print("¦ " + board[2][0] + "  ¦");
                    System.out.print(" " + board[2][1] + "  ¦");
                    System.out.println(" " + board[2][2] + "  ¦ ");
                    System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");*/
                }
            }
        }
    }
        //System.out.println(total);
        /*If player A input = X
         * If player B input = O
         */
            /*board[0][0] = "1a";
            board[0][1] = "2a";
            board[0][2] = "3a";
            board[1][0] = "1b";
            board[1][1] = "2b";
            board[1][2] = "3b";
            board[2][0] = "1c";
            board[2][1] = "2c";
            board[2][2] = "3c";*/

    /* returns true if there is a space at the given proposed move
    coordinates which means it is a legal move.
     check for valid move*/
        //private static boolean isValidMove ( int row, int col)

           // boolean isValidMove = false;

          //  return isValidMove;

    /* checks to see if there is a win state on the current board
    for the specified player (X or O) This method in turn calls three additional methods
    that break down the 3 kinds of wins that are possible
    // check for win

    private static boolean isWin(String player)
    {

    }

    // checks for a col win for specified player
    private static boolean isColWin(String player)
    {

    }

    // checks for a row win for the specified player
    private static boolean isRowWin(String player)
    {

    }
    // checks for a diagonal win for the specified player
    private static boolean isDiagnalWin(String player)
    {

    }

    /* checks for a tie condition: all spaces on the board are filled OR there is an X
    and an O in every win vector (i.e. all possible 8 wins are blocked by having both
    and X and an O in them.)

    private static boolean isTie()
    {

    }

}
*/
