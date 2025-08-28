package util;

public class ColorChar {
    private static final String BLUE = "\u001B[34m";
    private static final String RESET = "\u001B[0m";
    private static final String GREEN = "\u001B[32m";
    private static final String RED = "\u001B[31m";

    public static String getBlue(String str) {
        return BLUE + str + RESET;
    }

    public static String getGreen(String str) {
        return GREEN + str + RESET;
    }

    public static String getRed(String str) {
        return RED + str + RESET;
    }
}
