package es.ull.esit.utilities;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Collection of general-purpose utility routines used by the TOPTW project.
 *
 * This class groups formatting helpers, simple I/O helpers and small numeric
 * utilities. Methods are documented with Doxygen/Javadoc comments so the
 * generated documentation includes usage information.
 */
public class ExpositoUtilities {

    public static final int DEFAULT_COLUMN_WIDTH = 10;
    public static final int ALIGNMENT_LEFT = 1;
    public static final int ALIGNMENT_RIGHT = 2;

    /**
     * Private constructor to hide the implicit public one.
     * This class only contains static utility methods.
     */
    private ExpositoUtilities() {
        // Utility class should not be instantiated
    }

    /**
     * Returns the first index of {@code element} in {@code vector} or -1 if not
     * found. Internal helper, kept package-private.
     *
     * @param vector array to search
     * @param element element to find
     * @return first index of element or -1
     */
    private static int getFirstAppearance(int[] vector, int element) {
        for (int i = 0; i < vector.length; i++) {
            if (vector[i] == element) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Prints the contents of a text file to stdout line by line. Exceptions are
     * logged but not rethrown to keep utility usage simple in demos and tools.
     *
     * @param file path to the file to print
     */
    public static void printFile(String file) {
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Logger.getLogger(ExpositoUtilities.class.getName()).info(line);
            }
        } catch (IOException ex) {
            Logger.getLogger(ExpositoUtilities.class.getName()).log(Level.SEVERE, "Error reading file: " + file, ex);
        }
    }

    /**
     * Normalizes a string by replacing tabs with spaces, collapsing repeated
     * spaces and trimming leading/trailing whitespace.
     *
     * @param string input string
     * @return simplified string
     */
    public static String simplifyString(String string) {
        string = string.replace("\t", " ");
        string = string.replaceAll(" {2,}", " ");
        string = string.trim();
        return string;
    }

    /**
     * Multiplies two matrices (a * b) and returns the product. Returns an
     * empty matrix when {@code a.length == 0} or {@code null} when inner
     * dimensions do not match.
     *
     * @param a left matrix
     * @param b right matrix
     * @return product matrix or null on dimension mismatch
     */
    public static double[][] multiplyMatrices(double a[][], double b[][]) {
        if (a.length == 0 || a[0].length != b.length) {
            return new double[0][0];
        }
        int n = a[0].length;
        int m = a.length;
        int p = b[0].length;
        double ans[][] = new double[m][p];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < p; j++) {
                for (int k = 0; k < n; k++) {
                    ans[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        return ans;
    }

    /**
     * Writes the provided text to a file (overwrites if exists).
     *
     * @param file destination file path
     * @param text text to write
     * @throws IOException on I/O errors
     */
    public static void writeTextToFile(String file, String text) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write(text);
            writer.flush();
        }
    }

    /**
     * Returns a normalized string representation of a numeric string.
     * If the string represents an integer or double it will be formatted
     * accordingly. Otherwise the original string is returned.
     *
     * @param string input numeric string
     * @return formatted string
     */
    public static String getFormat(String string) {
        if (!ExpositoUtilities.isInteger(string)) {
            if (ExpositoUtilities.isDouble(string)) {
                double value = Double.parseDouble(string);
                string = ExpositoUtilities.getFormat(value);
            }
        }
        return string;
    }

    /**
     * Format a double value using three decimal places and '.' as decimal
     * separator.
     *
     * @param value numeric value
     * @return formatted string
     */
    public static String getFormat(double value) {
        DecimalFormat decimalFormatter = new DecimalFormat("0.000");
        DecimalFormatSymbols symbols = new DecimalFormatSymbols();
        symbols.setDecimalSeparator('.');
        decimalFormatter.setDecimalFormatSymbols(symbols);
        return decimalFormatter.format(value);
    }

    /**
     * Format a double value with a custom number of fractional digits.
     *
     * @param value numeric value
     * @param zeros number of fractional digits
     * @return formatted string
     */
    public static String getFormat(double value, int zeros) {
        StringBuilder formatBuilder = new StringBuilder("0.");
        formatBuilder.append("0".repeat(zeros));
        DecimalFormatSymbols symbols = new DecimalFormatSymbols();
        symbols.setDecimalSeparator('.');
        DecimalFormat formatter = new DecimalFormat(formatBuilder.toString());
        formatter.setDecimalFormatSymbols(symbols);
        return formatter.format(value);
    }

    /**
     * Format a string to a given fixed width with default right alignment.
     *
     * @param string the string to format
     * @param width field width
     * @return formatted string
     */
    public static String getFormat(String string, int width) {
        return ExpositoUtilities.getFormat(string, width, ExpositoUtilities.ALIGNMENT_RIGHT);
    }

    /**
     * Format a string to a given width and alignment
     *
     * @param string input
     * @param width field width
     * @param alignment ALIGNMENT_LEFT or ALIGNMENT_RIGHT
     * @return formatted string
     */
    public static String getFormat(String string, int width, int alignment) {
        StringBuilder format = new StringBuilder();
        format.append('%')
              .append(alignment == ExpositoUtilities.ALIGNMENT_LEFT ? "-" : "1$")
              .append(width)
              .append('s');
        return String.format(format.toString(), string);
    }

    public static String getFormat(List<String> strings, int width) {
        StringBuilder format = new StringBuilder();
        for (int i = 0; i < strings.size(); i++) {
            format.append("%").append(i + 1).append("$").append(width).append("s");
        }
        String[] data = new String[strings.size()];
        for (int t = 0; t < strings.size(); t++) {
            data[t] = ExpositoUtilities.getFormat(strings.get(t));
        }
        return String.format(format.toString(), (Object[]) data);
    }

    public static String getFormat(List<Integer> strings) {
        StringBuilder format = new StringBuilder();
        for (int i = 0; i < strings.size(); i++) {
            format.append("%").append(i + 1).append("$").append(DEFAULT_COLUMN_WIDTH).append("s");
        }
        Integer[] data = strings.toArray(new Integer[0]);
        return String.format(format.toString(), (Object[]) data);
    }

    public static String getFormat(String[] strings, int width) {
        int[] alignment = new int[strings.length];
        Arrays.fill(alignment, ExpositoUtilities.ALIGNMENT_RIGHT);
        int[] widths = new int[strings.length];
        Arrays.fill(widths, width);
        return ExpositoUtilities.getFormat(strings, widths, alignment);
    }
    
        public static String getFormat(String[][] matrixStrings, int width) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < matrixStrings.length; i++) {
            String[] strings = matrixStrings[i];
            int[] alignment = new int[strings.length];
            Arrays.fill(alignment, ExpositoUtilities.ALIGNMENT_RIGHT);
            int[] widths = new int[strings.length];
            Arrays.fill(widths, width);
            result.append(ExpositoUtilities.getFormat(strings, widths, alignment));
            if (i < (matrixStrings.length - 1)) {
                result.append('\n');
            }
        }
        return result.toString();
    }

    public static String getFormat(String[] strings) {
        int[] alignment = new int[strings.length];
        Arrays.fill(alignment, ExpositoUtilities.ALIGNMENT_RIGHT);
        int[] widths = new int[strings.length];
        Arrays.fill(widths, ExpositoUtilities.DEFAULT_COLUMN_WIDTH);
        return ExpositoUtilities.getFormat(strings, widths, alignment);
    }

    public static String getFormat(String[] strings, int[] width) {
        int[] alignment = new int[strings.length];
        Arrays.fill(alignment, ExpositoUtilities.ALIGNMENT_RIGHT);
        return ExpositoUtilities.getFormat(strings, width, alignment);
    }

    public static String getFormat(String[] strings, int[] width, int[] alignment) {
        String format = "";
        for (int i = 0; i < strings.length; i++) {
            if (alignment[i] == ExpositoUtilities.ALIGNMENT_LEFT) {
                format += "%" + (i + 1) + "$-" + width[i] + "s";
            } else {
                format += "%" + (i + 1) + "$" + width[i] + "s";
            }
        }
        String[] data = new String[strings.length];
        for (int t = 0; t < strings.length; t++) {
            data[t] = "" + ExpositoUtilities.getFormat(strings[t]);
        }
        return String.format(format, (Object[]) data);
    }

    /**
     * Returns true if the given string can be parsed as an integer.
     *
     * @param str input string
     * @return true if integer
     */
    public static boolean isInteger(String str) {
        try {
            Integer.parseInt(str);
            return true;
        } catch (Exception e) {
        }
        return false;
    }

    /**
     * Returns true if the given string can be parsed as a double.
     *
     * @param str input string
     * @return true if double
     */
    public static boolean isDouble(String str) {
        try {
            Double.parseDouble(str);
            return true;
        } catch (Exception e) {
        }
        return false;
    }

    /**
     * Tests whether the given distance matrix represents an acyclic graph
     * for the task nodes. The implementation assumes particular sentinel
     * values and layout used in the project.
     *
     * @param distanceMatrix adjacency/distances matrix
     * @return true if acyclic
     */
    public static boolean isAcyclic(int[][] distanceMatrix) {
        int numRealTasks = distanceMatrix.length - 2;
        int node = 1;
        boolean acyclic = true;
        while (acyclic && node <= numRealTasks) {
            if (ExpositoUtilities.thereIsPath(distanceMatrix, node)) {
                return false;
            }
            node++;
        }
        return true;
    }

    /**
     * Detects whether there exists a path from the specified node back to
     * itself (used to detect cycles).
     *
     * @param distanceMatrix adjacency/distances matrix
     * @param node starting node
     * @return true if a path exists back to node
     */
    public static boolean thereIsPath(int[][] distanceMatrix, int node) {
        HashSet<Integer> visits = new HashSet<>();
        HashSet<Integer> noVisits = new HashSet<>();
        for (int i = 0; i < distanceMatrix.length; i++) {
            if (i != node) {
                noVisits.add(i);
            }
        }
        visits.add(node);
        while (!visits.isEmpty()) {
            Iterator<Integer> it = visits.iterator();
            int toCheck = it.next();
            visits.remove(toCheck);
            for (int i = 0; i < distanceMatrix.length; i++) {
                if (toCheck != i && distanceMatrix[toCheck][i] != Integer.MAX_VALUE) {
                    if (i == node) {
                        return true;
                    }
                    if (noVisits.contains(i)) {
                        noVisits.remove(i);
                        visits.add(i);
                    }
                }
            }
        }
        return false;
    }
}
