import java.util.*;
import service.BMIService;
import dao.BMIRecordDAO;
import model.BMIRecord;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BMIRecordDAO dao = new BMIRecordDAO();

        while (true) {
            System.out.println("\n--- Smart BMI Tracker ---");
            System.out.println("1. Add new BMI record");
            System.out.println("2. View all BMI records");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter weight (kg): ");
                    double weight = sc.nextDouble();
                    System.out.print("Enter height (m): ");
                    double height = sc.nextDouble();

                    BMIRecord record = BMIService.createRecord(weight, height);
                    dao.saveRecord(record);

                    System.out.println("\nBMI: " + record.getBmi());
                    System.out.println("Status: " + record.getStatus());
                    System.out.println("Record saved successfully!");
                    break;

                case 2:
                    List<BMIRecord> records = dao.getAllRecords();
                    if (records.isEmpty()) {
                        System.out.println("No records found.");
                    } else {
                        System.out.println("\n--- BMI History ---");
                        for (BMIRecord r : records) {
                            System.out.println(r);
                        }
                    }
                    break;

                case 3:
                    System.out.println("Exiting...");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}