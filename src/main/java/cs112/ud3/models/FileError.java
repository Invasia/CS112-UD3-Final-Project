package cs112.ud3.models;

/**
 * FileError.java - Represents a quiz question model for the "File" category
 *
 * Represents a (mock) file-related error used in the Error Message Quiz.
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
 *  FileError : extends ErrorMessage
 * -------------------------------------------------------
 * - index : int
 * - CODES : int[] 					//static constant
 * - TITLES : String[] 				//static constant
 * - DETAILS : String[] 			//static constant
 * - PROMPTS : String[] 			//static constant
 * - CHOICES : String[][]			//static constant
 * - CORRECT : int[] 				//static constant
 * -------------------------------------------------------
 * + FileError()
 * + FileError(index : int)
 * + FileError(original : FileError)
 * - validateIndex : int
 * + getPrompt() : String
 * + getChoices() : String[]
 * + getCorrectChoiceIndex() : int
 * + size() : int //static
 * -------------------------------------------------------
 */

public class FileError extends ErrorMessage {
    /*** QUESTION BANK  ***/
    //Recall parallel arrays refers to two or more arrays of the same size whose indices are closely related + order matters!
    private static final int[] CODES = {
            404, 117, 555, 808, 303, 409, 731
    };

    private static final String[] TITLES = {
            "File Not Found",
            "Permission Denied",
            "Save Failed",
            "Corrupted File",
            "File In Use",
            "Version Conflict",
            "Read-Only Drive"
    };

    private static final String[] DETAILS = {
            "The document you swore you saved.",
            "You shall not pass!",
            "You closed the app before hitting save.",
            "The document became abstract art.",
            "That document is busy right now.",
            "Two cooks are editing the same document.",
            "The disk politely refuses to change."
    };

    private static final String[] PROMPTS = {
            "What likely happened?",
            "What's the real reason?",
            "What happened here?",
            "What's your next move?",
            "What's really going on?",
            "What's your next move?",
            "What happened?"
    };

    private static final String[][] CHOICES = {
            { "The file deleted itself out of shame", "Your computer ran away", "It's hiding in your Downloads folder" },
            { "Gandalf actually guards your folders", "Missing file permissions", "Blame IT" },
            { "The system dislikes you personally", "Your trusted autosave too much", "The computer hates fun"},
            { "Restore from backup", "Submit as modern art", "Blame AI" },
            { "It's emotionally unavailable", "It's unionized", "Another program has it open"  },
            { "Resolve the merge or close the other editor", "Delete their copy", "Rename to final_FINAL2.docx" },
            { "You're saving a read-only or locked location", "It got upset from being forced to convert into a modern USB stick", "Your mouse is tired" }
    };

    private static final int[] CORRECT = {
            2, 1, 1, 0, 2, 0, 0
    };

    private final int index; //which question in this bank

    /*** CATEGORY DEFAULTS ***/
    public static final boolean DEFAULT_RETRYABLE = true;
    public static final String DEFAULT_SEVERITY = "MEDIUM";
    public static final String DEFAULT_ORIGIN = "FileError";

    /*** CONSTRUCTOR METHODS ***/
    /**
     * Default constructor, will default to the first question.
     */
    public FileError() {
        this(0); //avoids referencing an uninitialized variable

    }

    /**
     * Full constructor builds object with all data for instance variables provided.
     * If arguments are not valid, program shuts down with error message
     *
     * @param index
     */
    public FileError(int index) {
        super(FileError.CODES[validateIndex(index)], FileError.TITLES[index], FileError.DETAILS[index],
                FileError.DEFAULT_RETRYABLE, FileError.DEFAULT_SEVERITY, FileError.DEFAULT_ORIGIN);
        this.index = index;
    }

    /**
     * Copy constructor builds object with all data from ErrorMessage object provided. No
     * changes made to original object, no shallow copying.
     *
     * @param original FileError object to be copied
     */
    public FileError(FileError original) {
        super(original);
        this.index = original.index;
    }

    /*** EXTRA METHODS ***/
    /**
     * Validates that the provided question index is within range of the FileError question bank.
     * If the index is invalid, an IllegalArgumentException is thrown.
     *
     * @param index the question index to validate
     * @return the validated index (if valid)
     * @throws IllegalArgumentException if the index is less than 0 or greater than or equal to CODES.length
     */
    private static int validateIndex(int index) throws IllegalArgumentException {
        if (index < 0 || index >= CODES.length) {
            throw new IllegalArgumentException("FileError index out of range: " + index);
        }
        return index;
    }

    /**
     * Gets the quiz prompt associated with the current FileError question.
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
     * Gets the index of the correct answer choice for the current FileError question.
     *
     * @return an integer representing the correct choice index (0=A, 1=B, 2=C)
     */
    @Override
    public int getCorrectChoiceIndex() {
        return CORRECT[index];
    }

    /**
     * Returns the total number of FileError questions available in the question bank.
     *
     * @return the total number of questions stored in this class
     */
    public static int size() {
        return CODES.length;
    }
}
