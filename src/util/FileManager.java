
package util;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedWriter;
import java.util.ArrayList;

import model.Installment;

public class FileManager {

    public void exportSchedule(ArrayList<Installment> installments) {

        File folder = new File("reports");

        if (!folder.exists()) {
            folder.mkdir();
        }

        String fileName = "reports/repayment_schedule.csv";

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(fileName))) {

            writer.write("Installment Number,Due Date,Opening Balance,"
                    + "Principal,Interest,EMI,Closing Balance,Status");

            writer.newLine();

            for (Installment installment : installments) {

                writer.write(
                        installment.getInstallmentNumber() + "," +
                        installment.getDueDate() + "," +
                        installment.getOpeningBalance() + "," +
                        installment.getPrincipalComponent() + "," +
                        installment.getInterestComponent() + "," +
                        installment.getEmiAmount() + "," +
                        installment.getClosingBalance() + "," +
                        installment.getStatus()
                );

                writer.newLine();
            }

            System.out.println("Repayment schedule exported successfully!");
            System.out.println("File location: " + fileName);

        } catch (IOException e) {
            System.out.println("Error exporting file: " + e.getMessage());
        }
    }
}
