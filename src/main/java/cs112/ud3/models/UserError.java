package cs112.ud3.models;

/**
 * UserError.java - Represents a quiz question model for the "User" category
 *
 * Represents a (mock) user-related error used in the Error Message Quiz.
 * Each instance selects one entry from this class's question bank (parallel arrays) by index,
 * including a numeric integer code, details, prompt, multiple-choice options, and the correct answer index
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
 *  UserError : extends ErrorMessage
 * -------------------------------------------------------
 * - index : int
 * - CODES : int[] 					//static constant
 * - TITLES : String[] 				//static constant
 * - DETAILS : String[] 			//static constant
 * - PROMPTS : String[] 			//static constant
 * - CHOICES : String[][]			//static constant
 * - CORRECT : int[] 				//static constant
 * -------------------------------------------------------
 * + UserError()
 * + UserError(index : int)
 * + UserError(original : UserError)
 * - validateIndex : int
 * + getPrompt() : String
 * + getChoices() : String[]
 * + getCorrectChoiceIndex() : int
 * + size() : int //static
 * -------------------------------------------------------
 */

public class UserError extends ErrorMessage {
    /*** QUESTION BANK  ***/
    //Recall parallel arrays refers to two or more arrays of the same size whose indices are closely related + order matters!
    private static final int[] CODES = {
            101, 230, 999, 909, 123, 321, 401
    };

    private static final String[] TITLES = {
            "Forgot Attachment",
            "Caps Lock Mishap",
            "Unknown Command",
            "Message Sent to Wrong Chat",
            "Reply-All Disaster",
            "Wrong File Type",
            "Password Has Extra Space"

    };

    private static final String[] DETAILS = {
            "You pressed send without attaching the file.",
            "Caps Lock was on during password entry.",
            "You typed an invalid command.",
            "Oops! You sent a message to the wrong person.",
            "You accidentally emailed the entire company.",
            "Tried to upload a .jpg where a .pdf was required.",
            "Login fails because a sneaky space hitched a ride."
    };

    private static final String[] PROMPTS = {
            "What does this usually mean?",
            "What's the fix?",
            "Why did this happen?",
            "What should you do next?",
            "What's your next move?",
            "What should you do?",
            "Likely fix?"
    };

    private static final String[][] CHOICES = {
            { "You forgot to attach the file", "Outlook exploded", "The internet ate your homework" },
            { "Blame IT", "Smash the keyboard", "Calmly retype your password" },
            { "The computer hates fun", "You typed an invalid command", "Unicode overload" },
            { "Delete the app", "Move to another country", "Pretend it was intentional" },
            { "Blame your cat", "Send another apology", "Hide under your desk" },
            { "Convert/export to PDF", "Rename .jpg to .pdf", "Convert it into a GIF then email a complaint to IT" },
            { "Switch accounts", "Change your keyboard", "Retype the password carefully (no spaces)" }
    };

    private static final int[] CORRECT = {
            0, 2, 1, 2, 1, 0, 2
    };

    private final int index; //which question in this bank

    /*** CATEGORY DEFAULTS ***/
    public static final boolean DEFAULT_RETRYABLE = true;
    public static final String DEFAULT_SEVERITY = "LOW";
    public static final String DEFAULT_ORIGIN = "UserError";

    /*** CONSTRUCTOR METHODS ***/
    /**
     * Default constructor, will default to the first question.
     */
    public UserError() {
        this(0); //avoids referencing an uninitialized variable

    }

    /**
     * Full constructor builds object with all data for instance variables provided.
     * If arguments are not valid, program shuts down with error message.
     *
     * @param index
     */
    public UserError(int index) {
        super(UserError.CODES[validateIndex(index)], UserError.TITLES[index], UserError.DETAILS[index],
                UserError.DEFAULT_RETRYABLE, UserError.DEFAULT_SEVERITY, UserError.DEFAULT_ORIGIN);
        this.index = index;
    }

    /**
     * Copy constructor builds object with all data from ErrorMessage object provided. No
     * changes made to original object, no shallow copying.
     *
     * @param original UserError object to be copied
     */
    public UserError(UserError original) {
        super(original);
        this.index = original.index;
    }

    /*** EXTRA METHODS ***/
    /**
     * Validates that the provided question index is within range of the UserError question bank.
     * If the index is invalid, an IllegalArgumentException is thrown.
     *
     * @param index the question index to validate
     * @return the validated index (if valid)
     * @throws IllegalArgumentException if the index is less than 0 or greater than or equal to CODES.length
     */
    private static int validateIndex(int index) throws IllegalArgumentException {
        if (index < 0 || index >= CODES.length) {
            throw new IllegalArgumentException("UserError index out of range: " + index);
        }
        return index;
    }

    /**
     * Gets the quiz prompt associated with the current UserError question.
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
     * Gets the index of the correct answer choice for the current UserError question.
     *
     * @return an integer representing the correct choice index (0=A, 1=B, 2=C)
     */
    @Override
    public int getCorrectChoiceIndex() {
        return CORRECT[index];
    }

    /**
     * Returns the total number of UserError questions available in the question bank.
     *
     * @return the total number of questions stored in this class
     */
    public static int size() {
        return CODES.length;
    }
}