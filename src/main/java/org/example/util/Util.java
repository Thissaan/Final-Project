package org.example.util;

public class Util {

    /**
     * Converts a String in Title case format
     * @param str The string given
     * @return String in title case
     */
    public static String toTitleCase(String str) {
        if (str == null) {
            return null;
        }

        String[] words = str.split(" ", -1);
        String result = "";

        for (int i = 0; i < words.length; i++) {
            String word = words[i];

            if (!word.isEmpty()) {
                word = word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
            }

            result += word;
            if (i < words.length - 1) {
                result += " ";
            }
        }

        return result;
    }
}
