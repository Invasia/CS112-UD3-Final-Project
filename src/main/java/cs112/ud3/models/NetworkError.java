package cs112.ud3.models;

/**
 * NetworkError.java - Represents a quiz question model for the "Network" category
 *
 * Represents a (mock) network-related error used in the Error Message Quiz.
 * Each instance selects one entry from this class's question bank (parallel arrays) by index,
 * including a numeric integer code, details, prompt, multiple-choice options, and the correct answer index.
 *
 *
 * Class Invariant:
 * - code must be 3-digit integer (100-999)
 * - title and details must not be null or empty
 * - severity must be one of the following exact values: "LOW", "MEDIUM", "HIGH"
 * - origin must be one of the following exact values: "NetworkError", "FileError", "UserError"
 * - if severity is "HIGH", retryable cannot be set to true
 *
 *
 * @author Janelle Yambao <janelleyambao@gmail.com>
 * @version 1.0
 */

/*
 * UML CLASS DIAGRAM:
 * -------------------------------------------------------
 *  NetworkError : extends ErrorMessage
 * -------------------------------------------------------
 * - index : int
 * - CODES : int[] 					//static constant
 * - TITLES : String[] 				//static constant
 * - DETAILS : String[] 			//static constant
 * - PROMPTS : String[] 			//static constant
 * - CHOICES : String[][]			//static constant
 * - CORRECT : int[] 				//static constant
 * -------------------------------------------------------
 * + NetworkError()
 * + NetworkError(index : int)
 * + NetworkError(original : NetworkError)
 * - validateIndex : int
 * + getPrompt() : String
 * + getChoices() : String[]
 * + getCorrectChoiceIndex() : int
 * + size() : int //static
 * -------------------------------------------------------
 */

public class NetworkError extends ErrorMessage {
    /*** QUESTION BANK  ***/
    //Recall parallel arrays refers to two or more arrays of the same size whose indices are closely related + order matters!
    private static final int[] CODES = {
            408, 504, 302, 999, 429, 502
    };

    private static final String[] TITLES = {
            "Request Timeout",
            "Gateway Timeout",
            "Redirect Loop",
            "DNS Error",
            "Too Many Requests",
            "Bad Gateway"
    };

    private static final String[] DETAILS = {
            "The Wi-Fi went to make a sandwich.",
            "The internet ghosted you.",
            "You're going in circles.",
            "The web went on vacation.",
            "You rate-limited yourself. The server needs a breather.",
            "The upstream server is having a mood."
    };

    private static final String[] PROMPTS = {
            "What's the best advice here?",
            "What should you do?",
            "What's the best fix?",
            "How do you fix it?",
            "Best fix?",
            "What should you do?"
    };

    private static final String[][] CHOICES = {
            { "Throw your router out the window", "Try again later", "Wait for the sandwich to finish" },
            { "Delete the internet", "Cry quietly", "Check your Wi-Fi" },
            { "Clear your cookies", "Keep spinning", "Sacrifice a USB" },
            { "Try yelling at your router", "Check your connection settings", "Wait for the web to return from Hawaii" },
            { "Open more tabs", "Spam refresh faster", "Wait a bit and try again" },
            { "Try again later or check the status page", "Reset your BIOS", "Buy a gold-plated Ethernet cable" }
    };

    private static final int[] CORRECT = {
            1, 2, 0, 1, 2, 0
    };

    private final int index; //which question in this bank

    /*** CATEGORY DEFAULTS ***/
    public static final boolean DEFAULT_RETRYABLE = true;
    public static final String DEFAULT_SEVERITY = "LOW";
    public static final String DEFAULT_ORIGIN = "NetworkError";

    /*** CONSTRUCTOR METHODS ***/
    /**
     * Default constructor, will default to the first question.
     */
    public NetworkError() {
        this(0); //avoids referencing an uninitialized variable

    }

    /**
     * Full constructor builds object with all data for instance variables provided.
     * If arguments are not valid, program shuts down with error message.
     *
     * @param index
     */
    public NetworkError(int index) {
        super(NetworkError.CODES[validateIndex(index)], NetworkError.TITLES[index], NetworkError.DETAILS[index],
                NetworkError.DEFAULT_RETRYABLE, NetworkError.DEFAULT_SEVERITY, NetworkError.DEFAULT_ORIGIN);
        this.index = index;
    }

    /**
     * Copy constructor builds object with all data from ErrorMessage object provided. No
     * changes made to original object, no shallow copying.
     *
     * @param original NetworkError object to be copied
     */
    public NetworkError(NetworkError original) {
        super(original);
        this.index = original.index;
    }

    /*** EXTRA METHODS ***/
    /**
     * Validates that the provided question index is within range of the NetworkError question bank.
     * If the index is invalid, an IllegalArgumentException is thrown.
     *
     * @param index the question index to validate
     * @return the validated index (if valid)
     * @throws IllegalArgumentException if the index is less than 0 or greater than or equal to CODES.length
     */
    private static int validateIndex(int index) throws IllegalArgumentException {
        if (index < 0 || index >= CODES.length) {
            throw new IllegalArgumentException("NetworkError index out of range: " + index);
        }
        return index;
    }

    /**
     * Gets the quiz prompt associated with the current NetworkError question.
     *
     * @return the prompt text for this question
     */
    @Override
    public String getPrompt() {
        return PROMPTS[index];
    }

    /**
     * Returns a copy of the multiple-choice options for the current question.
     * A defensive copy is made so that the original CHOICES array cannot be modified outside this class.
     *
     * @return an array of Strings containing the answer choices
     */
    @Override
    public String[] getChoices() {
        String[] questionChoices = CHOICES[index];
        String[] copyOfChoices = new String[questionChoices.length];
        System.arraycopy(questionChoices, 0, copyOfChoices, 0, questionChoices.length); //System.arraycopy Copies elements from one array to another
        return copyOfChoices;
    }

    /**
     * Gets the index of the correct answer choice for the current NetworkError question.
     *
     * @return an integer representing the correct choice index (0=A, 1=B, 2=C)
     */
    @Override
    public int getCorrectChoiceIndex() {
        return CORRECT[index];
    }

    /**
     * Returns the total number of NetworkError questions available in the question bank.
     *
     * @return the total number of questions stored in this class
     */
    public static int size() {
        return CODES.length;
    }
}
