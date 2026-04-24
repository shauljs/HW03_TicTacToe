import java.util.Scanner;
    public class SafeInput {
        //TicTacToe SafeInput Library Code//

        /** Guide:
         * @param pipe   a Scanner opened to read from System.in
         * @param prompt prompt for the user
         * @return a String response that is not zero length
         */

        /**
         * getNonZeroLenString Method:
         * Used when we don’t know what form the user’s response will be
         * But we do know that the response can't be blank
         */

        public static String getNonZeroLenString(Scanner pipe, String prompt) {
            Scanner in = new Scanner(System.in);
            String retString = "";
            do {
                System.out.print("\n" + prompt + ": "); // show prompt add space
                retString = pipe.nextLine();
                if (!retString.matches("[a-zA-Z]+")) {
                    System.out.println("Invalid data input. Run the program again and enter a valid input: ");
                    System.exit(0);
                }
            }
            while (retString.length() == 0);
            return retString;
        }

        /* getInt Method:
         * Prompts the user to input any integer
         */


        public static int getInt(Scanner pipe, String prompt) {
            int getInt = 0;
            String trash = "";
            boolean gotAValue = false;
            do
            {
                System.out.print(prompt);
                if (pipe.hasNextInt())
                {
                    getInt= pipe.nextInt();
                    gotAValue = true;
                }
                else
                {
                    trash = pipe.nextLine();
                    System.out.println("Invalid input: " + trash);
                }
            }
            while (!gotAValue);
            return getInt;
        }



        /* getDouble Method:
         * Prompts the user to input any double value
         */

        public static double getDouble(Scanner pipe, String prompt)
        {
            Scanner in = new Scanner(System.in);
            double getDouble = 0;
            String trash = "";
            boolean gotAValue = false;
            do
            {
                System.out.print(prompt);
                if (pipe.hasNextDouble())
                {
                    getDouble= pipe.nextDouble();
                    gotAValue = true;
                }
                else
                {
                    System.out.println("Invalid input: " + trash);
                    System.out.println("Run the program again and enter a valid amount!");
                    System.exit(0);  // terminate the program
                }
            }
            while (!gotAValue);
            return getDouble;
        }

        /*getRangedInt Method
         * Prompts the user to input an integer within a specified inclusive range
         * Inclusive means that low and high are valid inputs  */

        public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
            Scanner in = new Scanner(System.in);
            int getRangedInt = 0; // Set this to zero length. Loop runs until it isn’t

            System.out.print(prompt + " ");
            getRangedInt = pipe.nextInt(); //Accept input from user

            while (getRangedInt < low || getRangedInt > high) {
                System.out.println("Please enter a valid input: ");
                getRangedInt = in.nextInt();

            }
            return getRangedInt;
        }

        /*getRangedDouble Method
         * Prompts the user to input a double within a specified inclusive range. (inclusive means that low and high are valid inputs)
         * Again your method should build and append the range [lo – hi] to the prompt supplied by the user.
         * Low is the low value for the input range
         * High is the high value for the input range
         */

        public static double getRangedDouble(Scanner pipe, String prompt, double low, double high) {
            Scanner in = new Scanner(System.in);
            double getRangedDouble = 0; // Set this to zero length. Loop runs until it isn’t

            System.out.print(prompt + " ");
            getRangedDouble = pipe.nextDouble(); //Accept input from user

            while (getRangedDouble < low || getRangedDouble > high) {
                System.out.println("Please enter a valid input: ");
                getRangedDouble = in.nextDouble();

            }
            return getRangedDouble;
        }

        /* getYNConfirm Method
         * This is an input method that gets a Yes or No [Y/N] returning true for yes and false for no.
         * It should accept y, Y, yes, Yes, YES, n, N, no, No, NO as valid responses and loop until it gets one of them.
         * Read that carefully: it returns true or false not “Y” or “N” or “YES” or “NO”!
         */
        public static boolean getYNConfirm(Scanner pipe, String prompt) {
            Scanner in = new Scanner(System.in);

            boolean getYNConfirm = false;
            boolean returnTrueFalse = false;
            String userInput;

            System.out.print(prompt + "");
            do {
                userInput = pipe.next();
                switch (userInput) {
                    case "y", "Y", "yes", "Yes", "YES":
                        getYNConfirm = true;
                        returnTrueFalse = true;
                        break;
                    case "n", "N", "no", "No", "NO":
                        getYNConfirm = true;
                        returnTrueFalse = false;
                        break;
                    default:
                        System.out.println("Invalid input, please try again:");
                        getYNConfirm = false;
                        returnTrueFalse = false;


                }
            }
            while (!getYNConfirm);

            return returnTrueFalse;
        }

        /*getRegExStringMethod
         * Create a method called getRegExString that prompts the user to input a String that matches a RegEx pattern.
         * RegEx is the regEx pattern in java String format to use for matching
         */
        public static String getRegExString(Scanner pipe, String prompt, String regExPattern) {
            String value = "";
            boolean gotAValue = false;

            do {
                // show the prompt
                System.out.print(prompt + ": ");
                // input the data
                value = pipe.nextLine();
                // test to see if it is correct
                if (value.matches(regExPattern)) {
                    // We have a match this String passes!
                    gotAValue = true;
                } else {
                    System.out.println("\nInvalid input: " + value);
                }

            } while (!gotAValue);

            return value;
        }
    }

