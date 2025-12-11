package cs112.ud3.models;

/**
 * ErrorMessage.java - Represents a mock error message that will be later
 * formatted into a question for the Error Message Quiz program
 *
 * This class stores information about an error code by including its numeric code, title, short, detailed description,
 * severity level, whether the operation can be retried, and where the error originated from.
 *
 *
 * Class Invariant:
 * - code must be a 3-digit integer (100-999)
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
 *   ErrorMessage {abstract}
 * -------------------------------------------------------
 * - code : int
 * - title : String
 * - details : String
 * - severity : String
 * - retryable : boolean
 * - origin : String
 * -------------------------------------------------------
 * + ErrorMessage()
 * + ErrorMessage(code : int, title : String, details : String, retryable : boolean, severity : String, origin : String)
 * + ErrorMessage(original : ErrorMessage)
 * + setCode(code : int) : boolean
 * + setTitle(title : String) : boolean
 * + setDetails(details : String) : boolean
 * + setSeverity(severity : String) : boolean
 * + setRetryable(retryable : boolean) : boolean
 * + setOrigin(origin : String) : boolean
 * + setAll(code : int, title : String, details : String, retryable : boolean, severity : String, origin : String) : boolean
 * + getCode() : int
 * + getTitle() : String
 * + getDetails() : String
 * + getSeverity() : String
 * + getRetryable() : boolean
 * + getOrigin() : String
 * + toString() : String
 * + equals(other : Object) : boolean
 * - isInArray(allowedValues : String[], candidate : String) : boolean
 * + getPrompt() : String {abstract}
 * + getChoices() : String[] {abstract}
 * + getCorrectChoiceIndex() : int {abstract}
 * + diagnose(score : int) : String
 * + advice(score : int) : String
 * -------------------------------------------------------
 */

public abstract class ErrorMessage {

    /*** CONSTANT VARIABLES ***/
    public static final int DEFAULT_CODE = 404;
    public static final String DEFAULT_TITLE = "Mystery Error";
    public static final String DEFAULT_DETAILS = "Something went wrong... probably the cat's fault";
    public static final boolean DEFAULT_RETRYABLE = false;
    public static final String DEFAULT_SEVERITY = "LOW";
    public static final String DEFAULT_ORIGIN = "NetworkError";

    public static final String[] VALID_SEVERITY = { "LOW", "MEDIUM", "HIGH" };
    public static final String[] VALID_ORIGIN = { "NetworkError", "UserError", "FileError"};

    /*** INSTANCE VARIABLES ***/
    private int code;
    private String title;
    private String details;
    private boolean retryable; //used in tester class, not Main
    private String severity;
    private String origin;

    /*** CONSTRUCTOR METHODS ***/
    /**
     * Default constructor, builds default ErrorMessage object.
     */
    public ErrorMessage() {
        this(DEFAULT_CODE, DEFAULT_TITLE, DEFAULT_DETAILS, DEFAULT_RETRYABLE, DEFAULT_SEVERITY, DEFAULT_ORIGIN);
    }

    /**
     * Full constructor builds object with all data for instance variables provided.
     *
     * @param code      	3-digit integer error code (100-999)
     * @param title     	short label describing the error
     * @param details   	detailed description of what went wrong
     * @param retryable 	whether the operation can be retried
     * @param severity  	the level of seriousness of an error
     * @param origin 		the source of the error
     * @throws IllegalArgumentException if invalid data is given to constructor
     */
    public ErrorMessage(int code, String title, String details, boolean retryable, String severity, String origin) throws IllegalArgumentException {
        if (!this.setAll(code, title, details, retryable, severity, origin)) {
            throw new IllegalArgumentException("Invalid ErrorMessage data provided to full constructor");

        }
    }

    /**
     * Copy constructor builds object with all data from ErrorMessage object provided. No
     * changes made to original object, no shallow copying.
     *
     * @param original ErrorMessage object to be copied
     */
    public ErrorMessage(ErrorMessage original) throws IllegalArgumentException {
        if (original == null) {
            throw new IllegalArgumentException("Invalid ErrorMessage data provided to copy constructor");
        }
        this.setAll(original.code, original.title, original.details, original.retryable, original.severity, original.origin);
    }


    /*** MUTATOR METHODS (SETTERS) ***/

    /**
     * Sets the numeric code identifying the error (e.g. 404, 500, 707).
     *
     * @param code 3-digit integer error code (100-999)
     * @return true if the code is valid, false otherwise
     */
    public boolean setCode(int code) {
        if (code >= 100 && code <= 999) {
            this.code = code;
            return true;
        }
        return false;
    }


    /**
     * Sets the label or title describing the error type (e.g. "Bad Request").
     *
     * @param title short label describing the error
     * @return true if the title is valid, false otherwise
     */
    public boolean setTitle(String title) {
        if (title != null && title.length() > 0) {
            this.title = title;
            return true;
        } else {
            return false;
        }
    }


    /**
     * Sets a detailed, human-readable explanation of what went wrong.
     *
     * @param details detailed description of what went wrong
     * @return true if the details is valid, false otherwise
     */
    public boolean setDetails(String details) {
        if (details != null && details.length() > 0) {
            this.details = details;
            return true;
        } else {
            return false;
        }
    }

    /**
     * Sets whether the operation can be retried.
     * Note: IRL, if severity is HIGH, retryability is typically not allowed as the error is already critical
     *
     * @param retryable whether the operation can be retried
     * @return true if successfully set, false if restricted by severity
     */
    public boolean setRetryable(boolean retryable) {
        if ("HIGH".equals(this.severity) && retryable) {
            return false;
        }
        this.retryable = retryable;
        return true;
    }

    /**
     * Sets the level of severity/seriousness of the error.
     * Must match one of the valid values: LOW, MEDIUM, or HIGH
     *
     * @param severity the level of seriousness of an error
     * @return true if the severity is valid, false otherwise
     */
    public boolean setSeverity(String severity) {
        if (!ErrorMessage.isInArray(VALID_SEVERITY, severity)) {
            return false;
        }
        if ("HIGH".equals(severity) && this.retryable) { //Enforces if severity is HIGH, retryable must be false
            return false;
        }
        this.severity = severity;
        return true;
    }

    /**
     * Sets where the error originated.
     * Must match one of the valid values: NetworkError, FileError, or UserError
     *
     * @param origin the source of the error
     * @return true if the origin is valid, false otherwise
     */
    public boolean setOrigin(String origin) {
        if (ErrorMessage.isInArray(VALID_ORIGIN, origin)) {
            this.origin = origin;
            return true;
        } else {
            return false;
        }
    }

    /**
     * Sets all instance variables.
     *
     * @param code      	3-digit integer error code (100-999)
     * @param title     	short label describing the error
     * @param details   	detailed description of what went wrong
     * @param retryable 	whether the operation can be retried
     * @param severity  	the level of seriousness of an error
     * @param origin 		the source of the error
     * @return true if all values were valid and set successfully, false otherwise
     */
    public boolean setAll(int code, String title, String details, boolean retryable, String severity, String origin) {
        return this.setCode(code) && this.setTitle(title) && this.setDetails(details) && this.setRetryable(retryable)
                && this.setSeverity(severity) && this.setOrigin(origin);

    }

    /*** ACCESSOR METHODS (GETTERS) ***/

    /**
     * Gets the numeric code identifying the error (e.g. 404, 500, 707).
     *
     * @return 3-digit integer error code (100-999)
     */
    public int getCode() {
        return this.code;
    }

    /**
     * Gets the label or title describing the error type (e.g. "Bad Request").
     *
     * @return short label describing the error
     */
    public String getTitle() {
        return this.title;
    }

    /**
     * Gets a detailed, human-readable explanation of what went wrong.
     *
     * @return detailed description of what went wrong
     */
    public String getDetails() {
        return this.details;
    }

    /**
     * Gets whether the operation can be retried.
     *
     * @return whether the operation can be retried
     */
    public boolean getRetryable() {
        return this.retryable;
    }

    /**
     * Gets the level of severity/seriousness of the error.
     * Must match one of the valid values: LOW, MEDIUM, or HIGH
     *
     * @return the level of seriousness of an error
     */
    public String getSeverity() {
        return this.severity;
    }

    /**
     * Gets where the error originated.
     * Must match one of the valid values: NetworkError, FileError, or UserError
     *
     * @return the source of the error
     */
    public String getOrigin() {
        return this.origin;
    }


    /*** OTHER REQUIRED METHODS ***/

    /**
     * Returns a formatted String that lists all information about this error message.
     */
    @Override
    public String toString() {
        return String.format(
                "ErrorMessage:%n Code: %d%n Title: %s%n Details: %s%n Severity: %s%n Retryable: %b%n Origin: %s%n",
                this.code, this.title, this.details, this.severity, this.retryable, this.origin);
    }

    /**
     * Compares this ErrorMessage to another to check if all data matches.
     *
     * @param other the object to compare with
     * @return true if both have the same values, false otherwise
     */
    @Override
    public boolean equals(Object other) {
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        } else {
            ErrorMessage otherErrorMessage = (ErrorMessage) other;

            return this.code == otherErrorMessage.code
                    && this.title.equals(otherErrorMessage.title)
                    && this.details.equals(otherErrorMessage.details)
                    && this.retryable == otherErrorMessage.retryable
                    && this.severity.equals(otherErrorMessage.severity)
                    && this.origin.equals(otherErrorMessage.origin);
        }
    }


    /*** EXTRA METHODS ***/
    /**
     * Helper method used internally by setter methods to verify that a given candidate value
     * is one of the allowed/valid options defined in a constant array.
     *
     * @param allowedValues		array of permitted values (e.g. VALID_SEVERITY or VALID ORIGIN)
     * @param candidate 		the value being validated before assignment
     * @return true if candidate matches exactly one of the allowed/valid values, false otherwise
     */
    private static boolean isInArray(String[] allowedValues, String candidate) {
        if (allowedValues == null || candidate == null) {
            return false;
        }

        //from this point, compiler knows our array exists; proceed below
        int location = 0;
        boolean isPresent = false; //false bc we haven't found it yet

        while (!isPresent && location < allowedValues.length) {
            isPresent = allowedValues[location].equals(candidate);
            location++;
        }
        return isPresent;
    }

    /**
     * Determines a playful diagnosis based on the user's quiz score.
     *
     * @param score the number of correct answers (0-20)
     * @return a humorous diagnosis label
     * @throws IllegalArgumentException if score is negative or greater than 20
     */
    public String diagnose(int score) throws IllegalArgumentException {
        if (score < 0 || score > 20) {
            throw new IllegalArgumentException("Score must be between 0 and 20");
        }

        if (score >= 18) {
            return "Certified Tech Oracle";
        } else if (score >= 16) {
            return "Full-Stack Superhero";
        } else if (score >= 13) {
            return "Bug Whisperer in Training";
        } else if (score >= 10) {
            return "Casual Coder with Potential";
        } else if (score >= 6) {
            return "Reboot Recommended: Self-Esteem.dll Missing";
        } else if (score >= 1) {
            return "User Operating on Safe Mode"; //I want to make a new label for this one, I don't like this one
        } else {
            return "Error 404: Knowledge Not Found";
        }
    }

    /**
     * Determines humorous advice based on the user's quiz performance.
     *
     * @param score the number of correct answers (0-20)
     * @return a witty suggestion for improvement
     * @throws IllegalArgumentException if score is negative or greater than 20
     */
    public String advice(int score) throws IllegalArgumentException {
        if (score < 0 || score > 20) {
            throw new IllegalArgumentException("Score must be between 0 and 20");
        }

        if (score >= 18) {
            return "You've transcended debugging - reality bends to your syntax.";
        } else if (score >= 16) {
            return "You're practically debugging reality itself.";
        } else if (score >= 13) {
            return "Maybe update your firmware and try again?";
        } else if (score >= 10) {
            return "Keep practicing - your stack trace has promise!";
        } else if (score >= 6) {
            return "Try restarting your brain and reloading some coffee.";
        } else if (score >= 1) {
            return "Small errors today prevent big crashes tomorrow.";
        } else {
            return "Achievement Unlocked: You've reached rock bottom of the stack trace.";
        }
    }

    /*** ABSTRACT METHODS ***/
    public abstract String getPrompt();
    public abstract String[] getChoices();
    public abstract int getCorrectChoiceIndex();

}
