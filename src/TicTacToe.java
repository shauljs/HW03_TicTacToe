//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       /* -create an empty tic tac toe board, 3 rows, 3 column
       - create a tic tac toe that keeps track of xs and os and each
       of the 9 elements will have an x, o, or a blank in it.
       -You will cycle back and forth from player X and player O
        -ask user to give a 1, 2, or 3
                -check to see if there is a win or a tie
                -stop the game if somebody wins
*/
        Scanner in = new Scanner(System.in);
        int rowMove = SafeInput.getRangedInt(in, "Please enter a row position (1-3)", 1, 3);
        int colMove = SafeInput.getRangedInt(in, "Please enter a column position (1-3)", 1, 3);
        boolean yesNo = SafeInput.getYNConfirm(in, "");


    }
}