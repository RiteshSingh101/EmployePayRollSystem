package com.payroll.util;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import com.payroll.model.Employee;
import com.payroll.model.Salary;

import javax.swing.*;
import java.io.File;
import java.io.FileOutputStream;
import java.time.LocalDate;

public class PDFGenerator {

    public static void generateSalarySlip(Employee emp, Salary salary) {

        try {
            // Open Save As dialog
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Save Salary Slip");

            // Default file name
            fileChooser.setSelectedFile(
                    new File("SalarySlip_" + emp.getEmpId() + ".pdf")
            );

            int userSelection = fileChooser.showSaveDialog(null);

            if (userSelection != JFileChooser.APPROVE_OPTION) {
                return; // user cancelled
            }

            File fileToSave = fileChooser.getSelectedFile();

            // Ensure .pdf extension
            if (!fileToSave.getName().toLowerCase().endsWith(".pdf")) {
                fileToSave = new File(fileToSave.getAbsolutePath() + ".pdf");
            }

            Document document = new Document();
            PdfWriter.getInstance(
                    document,
                    new FileOutputStream(fileToSave)
            );

            document.open();

            document.add(new Paragraph("EMPLOYEE PAYROLL SYSTEM"));
            document.add(new Paragraph("Salary Slip"));
            document.add(new Paragraph("Date: " + LocalDate.now()));
            document.add(new Paragraph("----------------------------------"));

            document.add(new Paragraph("Employee ID: " + emp.getEmpId()));
            document.add(new Paragraph("Name: " + emp.getName()));
            document.add(new Paragraph("Department: " + emp.getDepartment()));
            document.add(new Paragraph("Designation: " + emp.getDesignation()));

            document.add(new Paragraph("----------------------------------"));
            document.add(new Paragraph("Basic Salary: " + salary.getBasic()));
            document.add(new Paragraph("HRA: " + salary.getHra()));
            document.add(new Paragraph("DA: " + salary.getDa()));
            document.add(new Paragraph("PF: " + salary.getPf()));
            document.add(new Paragraph("----------------------------------"));
            document.add(new Paragraph("Net Salary: " + salary.getNetSalary()));

            document.close();

            JOptionPane.showMessageDialog(
                    null,
                    "PDF saved successfully:\n" + fileToSave.getAbsolutePath()
            );

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(
                    null,
                    "Error generating PDF",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
