package service;

import java.time.LocalDate;
import model.BMIRecord;

public class BMIService {

    public static double calculateBMI(double weight, double height) {
        return weight / (height * height);
    }

    public static String getStatus(double bmi) {
        if (bmi < 18.5) return "Underweight";
        else if (bmi < 25) return "Normal";
        else if (bmi < 30) return "Overweight";
        else return "Obese";
    }

    public static BMIRecord createRecord(double weight, double height) {
        double bmi = calculateBMI(weight, height);
        String status = getStatus(bmi);
        return new BMIRecord(weight, height, bmi, status, LocalDate.now());
    }
}