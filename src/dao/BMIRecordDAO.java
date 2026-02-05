package dao;

import model.BMIRecord;
import java.io.*;
import java.util.*;

public class BMIRecordDAO {

    private static final String FILE_PATH = "data/bmi_records.txt";

    public void saveRecord(BMIRecord record) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            bw.write(record.getDate() + "," + record.getWeight() + "," + record.getHeight() + "," + record.getBmi() + "," + record.getStatus());
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<BMIRecord> getAllRecords() {
        List<BMIRecord> records = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                records.add(new BMIRecord(
                        Double.parseDouble(parts[1]),
                        Double.parseDouble(parts[2]),
                        Double.parseDouble(parts[3]),
                        parts[4],
                        java.time.LocalDate.parse(parts[0])
                ));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return records;
    }
}