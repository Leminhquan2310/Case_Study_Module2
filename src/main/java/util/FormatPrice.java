package util;

import java.text.DecimalFormat;

public class FormatPrice {
    public static String doublePrice(double price) {
        DecimalFormat decimalFormat = new DecimalFormat("#,###.00");
        return decimalFormat.format(price);
    }
}
