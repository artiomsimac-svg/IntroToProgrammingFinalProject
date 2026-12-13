package util;

public class Util {

    /**
     * converts any string into title case form for example "one two three four" -> "One Two Three Four"
     * @param str the original string
     * @return the string in title case
     */
    public static String toTitleCase(String str) {
        String strInTitleCase = "";
        String[] words = str.split(" ");
        for (String word : words) {
            if (!word.isEmpty()) {
                String wordInTitleCase = word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
                strInTitleCase += wordInTitleCase + " ";
            }
        }
        return strInTitleCase.trim();
    }
}
