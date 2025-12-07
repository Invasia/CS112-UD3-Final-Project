package cs112.ud3.models;

/**
 * InvalidAnswerInputException.java - Custom exception for invalid quiz input
 *
 * Thrown when user enters an invalid choice (e.g. not A, B or C) during the Error Message Quiz. It helps enforce
 * input validation and allows the program to re-prompt the user without restarting the quiz.
 *
 * @author Janelle Yambao <janelleyambao@gmail.com>
 * @version 1.0
 */

public class InvalidAnswerInputException extends RuntimeException {
    public InvalidAnswerInputException(String input, int maxChoices) {
        super("Invalid choice: \"" + input + "\". Enter a letter A-" + (char)('A' + maxChoices - 1) + ".");
    }
}
