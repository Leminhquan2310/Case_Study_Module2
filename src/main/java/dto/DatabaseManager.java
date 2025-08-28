package dto;

import management.IManager;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public abstract class DatabaseManager<T> implements IManager<T> {
    private File file;

    public DatabaseManager(String filePath) {
        this.file = new File(filePath);
    }

    abstract public T getDataFromLine(String line);

    abstract public String getStringFromData(T t);

    public List<T> readFile() {
        List<T> list = new ArrayList<>();
        try(BufferedReader br = new BufferedReader(new FileReader(file))){
            String line= "";
            while ((line = br.readLine()) != null) {
                T item = getDataFromLine(line);
                list.add(item);
            }
            return list;
        } catch (IOException e){
            System.err.println("Không tìm thấy file");
        }
        return null;
    }

    public void writeFile(List<T> list) {
        StringBuilder listStr = new StringBuilder();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))){
            for (T t : list) {
                String str = getStringFromData(t) + "\n";
                listStr.append(str);
            }
            bw.write(listStr.toString());
        } catch (IOException e) {
            System.err.println("Không tìm thấy file");
        }
    }
}
