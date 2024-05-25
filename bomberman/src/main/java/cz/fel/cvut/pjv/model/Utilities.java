package cz.fel.cvut.pjv.model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Utility class for loading files and parsing strings.
 */
public class Utilities {

    private Utilities() {
    }

    /**
     * Load a file as a string.
     * @param path path to the file
     * @return file as a string
     */
    public static String loadFileAsString(String path) {
        StringBuilder builder = new StringBuilder();
        try {
            BufferedReader br = new BufferedReader(new FileReader(path));
            String line;
            while ((line = br.readLine()) != null) {
                builder.append(line + "\n");
            }
            br.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return builder.toString();
    }

    /**
     * Parse a string to an integer.
     * @param number string to parse
     * @return parsed integer
     */
    public static int parseInt(String number) {
        try {
            return Integer.parseInt(number);
        } catch (NumberFormatException e) {
            e.printStackTrace();
            return 0;
        }
    }

    /**
     * Parse a string to a float.
     * @param number string to parse
     * @return parsed float
     */
    public static float parseFloat(String number){
        try{
            return Float.parseFloat(number);
        } catch (NumberFormatException e){
            e.printStackTrace();
            return 0;
        }
    }

    /**
     * Check if a filename is valid.
     * @param filename filename to check
     * @return true if the filename is valid, false otherwise
     */
    public static boolean isValidFilename(String filename) {
        // Regular expression to check if filename contains any invalid characters or spaces
        String regex = "^[^\\\\/:*?\"<>|\\s]+$";
        return filename.matches(regex);
    }
}
