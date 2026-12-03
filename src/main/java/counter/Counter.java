package counter;

/**
 * Defines the operations for analysing a sentence.
 */
public interface Counter {

    /**
     * Counts the words in a sentence.
     *
     * @param sentence the input string to analyze
     * @return the number of words
     */
    int countWords(String sentence);

    /**
     * Counts the alphabetic letters in a sentence.
     *
     * @param sentence the input string to analyze
     * @return the number of letters
     */
    int countLetters(String sentence);

    /**
     * Gets the total length of a sentence, including spaces.
     *
     * @param sentence the input string to analyze
     * @return the number of characters
     */
    int getLength(String sentence);
}