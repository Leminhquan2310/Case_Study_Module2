package config;

import model.Machine;

import java.io.*;

public class MachineConfig {
    private static final String CONFIG_FILE = "src/main/resources/database/data_unique.csv";
    private static double priceEachHour;

    static {
        loadPrice();
    }

    private static void loadPrice() {
        File file = new File(CONFIG_FILE);
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String priceStr = br.readLine();
            priceEachHour = priceStr.trim().isEmpty() ? 0.0 : Double.parseDouble(priceStr);
        } catch (IOException e) {
            System.out.println("Lỗi");
        }
    }

    public static double getPriceEachHour() {
        return priceEachHour;
    }

    public static void setPriceEachHour(double priceEachHour) {
        priceEachHour = priceEachHour;
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(CONFIG_FILE))) {
            bw.write(priceEachHour + "");
        } catch (IOException e) {
            System.err.println("Lỗi ghi file");
        }
    }

}
