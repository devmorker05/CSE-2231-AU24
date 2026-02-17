import java.util.Comparator;
import java.util.Map;
import java.util.Set;

import components.map.Map.Pair;
import components.map.Map1L;
import components.sequence.Sequence;
import components.sequence.Sequence1L;
import components.set.Set1L;
import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;
import components.sortingmachine.SortingMachine;
import components.sortingmachine.SortingMachine2;

/**
 * Generates a tag cloud to a html file from a given input text using Standard
 * Java components.
 *
 * @author Dev and Steve
 */
public final class tagCloudGenerator {

    /**
     * No argument constructor--private to prevent instantiation.
     */
    private tagCloudGenerator() {
    }

    /**
     * Max font size.
     */
    private static final int MAX_FONT_SIZE = 60;
    /**
     * The min font size.
     */
    private static final int DEFAULT_FONT_SIZE = 12;

    /**
     * Creates a set of all the possible word separators.
     */
    public static void defineSeparators(Set<Character> s) {
        s.add('\t\n\r');
        s.add(',');
        s.add('-');
        s.add('.');
        s.add('!');
        s.add('?');
        s.add('[');
        s.add(']');
        s.add('''');
        s.add(';');
        s.add(':');
        s.add('/');
        s.add('(');
        s.add(')');
        s.add('"');
    }

    /**
     * Outputs the topmost tags which open multiple HTML elements for the
     * generated file.
     *
     * @param out
     *            The html where the header is outputed.
     *
     * @param fileName
     *            The location and name of the input file.
     * @param n
     *            The number of times the word appear in the text
     *
     **/

    private static void outputHeader(SimpleWriter out, String fileName, int n) {
        out.println("<html><head><title>Top " + n + " words in " + fileName
                + "</title>");
        out.println(
                "<link href=\"doc/tagcloud.css\" rel=\"stylesheet\" type=\"text/css\">");
        out.println("</head><body><h2>Top " + n + " words in " + fileName
                + "</h2>");
        out.println("<hr>");
        out.println("<div glass = \"cdiv\">");
        out.println("<p closs = \"cbox\">");
    }

    /**
     * Outputs the bottomost tags which close multiple HTML elements for the
     * generated file.
     *
     * @param out
     *            The html where the footer is outputed.
     */
    private static void outputFooter(SimpleWriter out) {
        out.println("</p></div></body></html>");
    }

    /**
     * Outputs HTML tags for top numWords words from the file represented by
     * input to output, followed by closing HTML tags.
     *
     * @param output
     *            HTML file being printed to
     * @param input
     *            input file that will be read
     * @param n
     *            desired number of words
     * @requires n > 0 and input is open
     * @ensures input.content = #output.content * tags for top n words
     */
    private static void outputTagCloud(SimpleWriter output, SimpleReader input,
            int n) {

        Map1L<String, Integer> countMap = new Map1L<String, Integer>();

        fillMap(countMap, SEPARATORS, input);

    }

    /**
     * Scans through the input file and adds words and their counts to a map.
     * Words are based off of given separators.
     *
     * @param countMap
     *            map that holds words and counts
     * @param input
     *            input file to be counted
     * @param separators
     *            set of characters that can separate words
     * @replaces countMap
     * @requires input is open
     * @ensures <pre>every key in the map is a word from input and each key
     *               has a value for how many times it appears in input
     *          </pre>
     */
    private static void fillMap(Map1L<String, Integer> countMap,
            SimpleReader input) {

        countMap.clear();
        while (!input.atEOS()) {
            String line = input.nextLine().toLowerCase();
            int position = 0;
            while (position < line.length()) {

                String word = nextWordOrSeparator(line, position, SEPARATORS);
                if (!SEPARATORS.contains(word.charAt(0))) {
                    if (!countMap.hasKey(word)) {
                        countMap.add(word, 1);
                    } else {
                        int newCount = countMap.value(word) + 1;
                        countMap.remove(word);
                        countMap.add(word, newCount);
                    }
                }

                position += word.length();
            }
        }
    }

    /**
     * Sorts the Queue terms by alphabetical order.
     *
     *
     * @param words
     *            An empty Queue<String> that will be used to sort the list of
     *            words by alphabetical order.
     * @param wordsWithCount
     *            A map of all the words in the input document with all of their
     *            counts.
     */
    public static void sortByAlpha() {
        Comparator<Pair<String, Integer>> alphabeticalOrder = new StringSort();
        SortingMachine<Map.Pair<String, Integer>> letterSort;
        letterSort = new SortingMachine2<Map.Pair<String, Integer>>(
                alphabeticalOrder);
    }

    /**
     * Seperates the words from the input file and stores them into a Sequence.
     *
     * @param words
     *            An empty Sequence<String> where words are seperated and stored
     *            from the imput file.
     * @param inputText
     *            The inputed document.
     */
    private static String nextWordOrSeperator(String text, int position,
            Set<Character> separators) {
        boolean isSeparator = separators.contains(text.charAt(position));

        int finalPosition = position + 1;
        while (finalPosition < text.length() && (separators
                .contains(text.charAt(finalPosition)) == isSeparator)) {
            finalPosition++;
        }

        return text.substring(position, finalPosition);
    }

    /**
     * Count the number of times words appear in decreasing order.
     */
    private static void countWords(Sequence<String> words,
            Map1L<String, Integer> wordsWithCount) {

        for (int i = 0; i < words.length(); i++) {
            if (!wordsWithCount.hasKey(words.entry(i))) {
                wordsWithCount.add(words.entry(i), 1);
            } else {
                int count = wordsWithCount.value(words.entry(i));
                wordsWithCount.replaceValue(words.entry(i), count + 1);
            }
        }
    }

    /**
     * Changes the font size based on how many times the word has appeared.
     */
    private static void changeFontSize(Map1L<String, Integer> wordsWithCount,
            Map1L<String, Integer> wordsWithFontSize, int numWords) {
        wordsWithFontSize.clear();
        int maxCount = 0;
        int minCount = 0;
        for (String key : wordsWithCount) {
            int count = wordsWithCount.value(key);
            if (count > maxCount) {
                maxCount = count;
            } else if (count < minCount) {
                minCount = count;
            }
        }
        int fontMultiplier = (MAX_FONT_SIZE - DEFAULT_FONT_SIZE)
                / (maxCount - minCount);
        for (Pair<String, Integer> key : wordsWithCount) {
            int count = wordsWithCount.value(key);
            int fontSize = count * fontMultiplier;
            wordsWithFontSize.add(key, fontSize);
        }
    }

    /**
     * Main method.
     *
     * @param args
     *            the command line arguments
     */
    public static void main(String[] args) {
        SimpleReader in = new SimpleReader1L();
        SimpleWriter out = new SimpleWriter1L();

        out.println("Enter the Input File: ");
        String fileName = in.nextLine()
        SimpleReader fileIn = new SimpleReader1L(fileName);
        // TODO check if the file exists or not and return error otherwise

        out.println("Enter the Output File: ");
        String outName = in.nextLine();
        SimpleWriter mainOut = new SimpleWriter1L(outName);
        // TODO check if the output directorty exists or not and return error otherwise

        out.println("Enter the Number of Words in the Generated Cloud Tag: ");
        String numTags = in.nextLine();
        numTags = Integer.parseInt(outName);

        Set<Character> seperators = new Set1L<>();
        defineSeparators(seperators);

        outputHeader(mainOut, fileName, DEFAULT_FONT_SIZE);
        Map1L <String, Integer> wordsWithCount = new Map1L<>();

        Sequence words = new Sequence1L<>();
        fillMap(wordsWithCount, fileIn);
        wordsWithCount.sortByAlpha();

        Map1L<String,Integer> wordsWithFontSize = wordsWithCount.newInstance();

        outputTagCloud(out,in,outNum);

        outputFooter(mainOut);
    }
}