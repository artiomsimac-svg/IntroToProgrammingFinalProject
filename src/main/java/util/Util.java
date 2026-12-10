package util;

public class Util {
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
