package cs112.ud3.models;

import java.util.ArrayList;     //one possible implementation of that interface
import java.util.Collections;
import java.util.List;          //interface

/**
 * QuizSession.java - Manages one full run of the Error Message Quiz (wrapper class)
 * -------------------------------------------------------
 *   QuizSession's ALGORITHM
 * -------------------------------------------------------
 * 1. DISPLAY Startup window
 * 2. Wait for user to press "OK"
 * 3. CREATE a new QuizSession:
 *      - BUILD full pool of error questions
 *      - SHUFFLE and SELECT up to 20
 *      - RESET score, index, and tracking lists
 * 4. FOR each question
 *      a. LOAD question into QuizQuestionController
 *      b. DISPLAY question number, details, prompt, and choices
 *      c. Wait for user to select a choice and press "Submit"
 *      d. VALIDATE answer and RECORD result in QuizSession
 *      e. DISPLAY feedback and wait for user to press "OK" to progress
 * 5. DISPLAY Results window once all questions completed & submitted
 *      a. LOAD Results screen
 *      b. DISPLAY score, diagnosis, and advice
 *      c. Allow user to:
 *          i.    show diagnosis text
 *          ii.   show advice text
 *          iii.  open the overview window
 *          iv.   retry the quiz
 * 6. (OPTIONAL) Allow user to make overview screen pop up
 * 7. (OPTIONAL) Allow user to RETRY quiz
 *      a. CREATE a new QuizSession
 *      b. RETURN to first question screen
 * 8. END when user closes the application
 * -------------------------------------------------------
 */

public class QuizSession {
    /*** CONSTANTS ***/
    private static final int MAX_QUESTIONS = 20;

    /*** INSTANCE VARIABLES ***/
    private final List<ErrorMessage> questions;     //20 questions total
    private final List<Integer> chosenAnswers;      //stores 1/2/3 for A/B/C
    private final List<Boolean> correctness;        //stores true/false for each question

    private int currentIndex;                       //question the user is currently on
    private int score;

    /*** METHODS ***/
    /**
     * Default constructor that initializes a new quiz session.
     * Builds and randomizes the question list and resets all counters.
     */
    public QuizSession() {
        this.questions = buildQuestionPool();
        this.chosenAnswers = new ArrayList<>();
        this.correctness = new ArrayList<>();
        this.currentIndex = 0;
        this.score = 0;
    }

    //GETTERS
    /**
     * Builds and returns a shuffled pool of questions consisting of the categories: NetworkError, UserError, and FileError.
     *
     * @return randomized list of ErrorMessage objects used for a single quiz session
     */
    private List<ErrorMessage> buildQuestionPool() {
        List<ErrorMessage> pool = new ArrayList<>();

        for (int i = 0; i < UserError.size(); i++) {
            pool.add(new UserError(i));
        }

        for (int i = 0; i < NetworkError.size(); i++) {
            pool.add(new NetworkError(i));
        }

        for (int i = 0; i < FileError.size(); i++) {
            pool.add(new FileError(i));
        }

        Collections.shuffle(pool);

        int count = Math.min(MAX_QUESTIONS, pool.size());
        return new ArrayList<>(pool.subList(0, count));
    }

    /**
     * Gets entire list of ErrorMessage objects for this session.
     * Needed by ResultsController so it can call diagnosis/advice on any model object
     *
     * @return list of ErrorMessage questions used in this quiz session
     */
    public List<ErrorMessage> getQuestions() {
        return questions;
    }

    /**
     * Gets current question the user is currently on.
     *
     * @return the active ErrorMessage object at the current index
     */
    public ErrorMessage getCurrentQuestion() {
        return questions.get(currentIndex);
    }

    /**
     * Gets the index of the question the user is currently answering.
     *
     * @return current question index (0-based)
     */
    public int getCurrentIndex() {
        return currentIndex;
    }

    /**
     * Gets total number of questions in the quiz session.
     *
     * @return number of questions selected for the quiz
     */
    public int getTotalQuestions() {
        return questions.size();
    }

    /**
     * Gets the user's current score.
     *
     * @return number of correctly answered questions
     */
    public int getScore() {
        return score;
    }

    /**
     * Gets list of all answer choices that the user selected.
     *
     * @return list of user-selected answer indices
     */
    public List<Integer> getChosenAnswers() {
        return chosenAnswers;
    }

    /**
     * Gets list showing whether each question was answered correctly (true) or incorrectly (false).
     *
     * @return list of correctness results for each question
     */
    public List<Boolean> getCorrectnessHistory() {
        return correctness;
    }

    /**
     * Records the user's answer for current question.
     * Updates the correctness list and increments score if correct.
     *
     * @param chosenIndex index of selected choice (0=A, 1=B, 2=C)
     */
    public void recordAnswer(int chosenIndex) {
        ErrorMessage current = getCurrentQuestion();
        int correctIndex = current.getCorrectChoiceIndex();

        chosenAnswers.add(chosenIndex);

        boolean isCorrect = (chosenIndex == correctIndex);
        correctness.add(isCorrect);

        if (isCorrect) {
            score++;
        }
    }

    /**
     * Advances (moves) to the next question.
     *
     * @return true if more questions exist, false if quiz reaches end
     */
    public boolean advance() {
        currentIndex++;
        return currentIndex < questions.size();
    }

    /**
     * Determines whether the quiz has finished.
     *
     * @return true when user  has answered all questions
     */
    public boolean isFinished() {
        return currentIndex >= questions.size();
    }

}
