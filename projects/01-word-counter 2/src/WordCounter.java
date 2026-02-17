import java.util.Comparator;

import components.map.Map;
import components.map.Map.Pair;
import components.map.Map1L;
import components.queue.Queue;
import components.queue.Queue1L;
import components.set.Set;
import components.set.Set1L;
import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

/**
 * This program counts words in a given input file and lists them in a table,
 * counting its occurrence.
 *
 * @author Steve Chen
 */
public final class WordCounter {

    /**
     * Prevent instantiation.
     */
    private WordCounter() {
    }

    /**
     * Class implementation for comparing strings.
     */
    private static class StringLT implements Comparator<String> {
        @Override
        public int compare(String o1, String o2) {
            return o1.compareTo(o2);
        }
    }

    /**
     * Define separators for the text.
     *
     * @param s
     *            Set to store separators
     */
    public static void defineSeparators(Set<Character> s) {
        s.add(' ');
        s.add('.');
        s.add(',');
        s.add(':');
        s.add(';');
        s.add('?');
        s.add('!');
        s.add('"');
        s.add('(');
        s.add(')');
        s.add('-');
    }

    /**
     * Check the existence of a separator, return string. Continue checking if
     * the next character is a separator. If it is, stop the loop and return the
     * final string.
     *
     * @param separators
     *            Set of separators
     * @param text
     *            Input text
     * @param position
     *            Current position in the text
     * @return A separated string
     */
    private static String nextWordOrSeparator(Set<Character> separators,
            String text, int position) {
        boolean separator = separators.contains(text.charAt(position));
        String str = "" + text.charAt(position);
        boolean whetherChar;
        int i = 1;

        if (position + i < text.length()) {
            whetherChar = separators.contains(text.charAt(position + i));
        } else {
            whetherChar = !separator;
        }

        while (whetherChar == separator) {
            str = str + text.charAt(position + i);
            i++;
            if (position + i < text.length()) {
                whetherChar = separators.contains(text.charAt(position + i));
            } else {
                whetherChar = !separator;
            }
        }
        return str;
    }

    /**
     * Create headers, titles, and tags.
     *
     * @param output
     *            Output HTML content
     */
    public static void newHeader(SimpleWriter output) {
        output.println("<!DOCTYPE html>");
        output.println("<html>");
        output.println("<head>");
        output.println("<style>table, th, td { border: 1px solid black; } "
                + "th, td { padding: 5px; }</style>");

        output.println("<title>Words count</title>");
        output.println("</head>");
        output.println("<body>");
        output.println(
                "<h2><b>Words counted in: " + output.name() + "</b></h2>");
        output.println("<table style='width:50%'>");
        output.println("<tr><th>Words</th><th>Counts</th></tr>");
    }

    /**
     * Create footers.
     *
     * @param output
     *            Output HTML footer content
     */
    public static void newFooter(SimpleWriter output) {
        output.println("</table>");
        output.println("</body>");
        output.println("</html>");
    }

    /**
     * Generate HTML page from the map of words and their counts.
     *
     * @param map
     *            Map of words and their counts
     * @param output
     *            Output HTML code
     */
    private static void newHTMLPage(Map<String, Integer> map,
            SimpleWriter output) {
        Comparator<String> alphabetizedOrder = new StringLT();
        newHeader(output);

        Queue<String> allWords = new Queue1L<>();
        for (Pair<String, Integer> pair : map) {
            allWords.enqueue(pair.key());
        }

        allWords.sort(alphabetizedOrder);

        for (String str : allWords) {
            if (map.hasKey(str)) {
                output.println("<tr><td>" + str + "</td><td>" + map.value(str)
                        + "</td></tr>");
            }
        }

        newFooter(output);
    }

    /**
     * Count words in the input file and generate an HTML output.
     *
     * @param input
     *            Input text file
     * @param output
     *            Output text file
     */
    private static void count(SimpleReader input, SimpleWriter output) {
        String line;
        String wordOrSeparator;
        int position;

        Set1L<Character> separators = new Set1L<>();
        defineSeparators(separators);

        Map1L<String, Integer> words = new Map1L<>();

        while (!input.atEOS()) {
            line = input.nextLine();
            position = 0;

            while (position < line.length()) {
                wordOrSeparator = nextWordOrSeparator(separators, line,
                        position).toLowerCase();
                position = position + wordOrSeparator.length();

                if (!separators.contains(wordOrSeparator.charAt(0))) {
                    if (words.hasKey(wordOrSeparator)) {
                        words.replaceValue(wordOrSeparator,
                                words.value(wordOrSeparator) + 1);
                    } else {
                        words.add(wordOrSeparator, 1);
                    }
                }
            }
        }
        newHTMLPage(words, output);
    }

    /**
     * The main method will pass arguments into other static methods.
     *
     * @param args
     *            Arguments
     */
    public static void main(String[] args) {
        SimpleReader input = new SimpleReader1L();
        SimpleWriter output = new SimpleWriter1L();

        output.print("Enter input file: ");
        SimpleReader inputFile = new SimpleReader1L(input.nextLine());

        output.print("Enter output file: ");
        SimpleWriter outputFile = new SimpleWriter1L(input.nextLine());

        count(inputFile, outputFile);

        inputFile.close();
        outputFile.close();
        input.close();
        output.close();
    }
}
