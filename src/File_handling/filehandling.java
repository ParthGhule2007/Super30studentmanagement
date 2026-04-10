package File_handling;

import java.io.*;
import java.util.*;

import org.*;

// Excel
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//import org.apache.poi.xwpf.usermodel.Document;

// PDF
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

public class filehandling {

    // ADD
    public void AddStudent(int ID, String name, Double marks) throws Exception {

        ArrayList<student> Students;

        try {
            Students = ReadFile();
        } catch (Exception e) {
            Students = new ArrayList<>();
        }

        if (name == null || name.trim().isEmpty()) {
            System.out.println("Invalid name.");
            return;
        }

        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks.");
            return;
        }

        for (student s : Students) {
            if (s.getID() == ID) {
                System.out.println("Duplicate ID.");
                return;
            }
        }

        Students.add(new student(ID, name, marks));
        WriteFile(Students);

        System.out.println("Student added.");
    }

    // WRITE
    public void WriteFile(ArrayList<student> Students) throws Exception {
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("student.dat"));
        oos.writeObject(Students);
        oos.close();
    }

    // READ
    public ArrayList<student> ReadFile() throws Exception {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("student.dat"));
        ArrayList<student> Students = (ArrayList<student>) ois.readObject();
        ois.close();
        return Students;
    }

    // VIEW
    public void VeiwAllStudents() throws Exception {
        ArrayList<student> Students = ReadFile();

        System.out.printf("%-10s %-20s %-10s\n", "ID", "Name", "Marks");
        System.out.println("---------------------------------------------");

        for (student s : Students) {
            System.out.println(s);
        }
    }

    // SEARCH
    public void SearchStudent(int ID) throws Exception {
        ArrayList<student> Students = ReadFile();

        boolean found = false;

        for (student s : Students) {
            if (s.getID() == ID) {
                System.out.println(s);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }
    }

    // UPDATE
    public void updateStudent(int ID, int ch) throws Exception {

        Scanner sc = new Scanner(System.in);
        ArrayList<student> Students = ReadFile();

        boolean found = false;

        for (student s : Students) {
            if (s.getID() == ID) {

                found = true;

                if (ch == 1) {
                    System.out.println("Enter new name:");
                    String name = sc.nextLine();

                    if (name.trim().isEmpty()) return;

                    s.setName(name);
                }

                else if (ch == 2) {
                    System.out.println("Enter new marks:");
                    double m = sc.nextDouble();

                    if (m < 0 || m > 100) return;

                    s.setMarks(m);
                }

                break;
            }
        }

        if (found) {
            WriteFile(Students);
            System.out.println("Updated.");
        } else {
            System.out.println("Not found.");
        }
    }

    // DELETE
    public void deleteStudent(int ID) throws Exception {

        ArrayList<student> Students = ReadFile();
        boolean found = false;

        for (int i = 0; i < Students.size(); i++) {
            if (Students.get(i).getID() == ID) {
                Students.remove(i);
                found = true;
                break;
            }
        }

        if (found) {
            WriteFile(Students);
            System.out.println("Deleted.");
        } else {
            System.out.println("Not found.");
        }
    }

    // SORT
    public void sortStudents() throws Exception {
        ArrayList<student> Students = ReadFile();

        Students.sort((a, b) -> Double.compare(b.getMarks(), a.getMarks()));

        for (student s : Students) {
            System.out.println(s);
        }
    }

    // TOPPER
    public void showTopper() throws Exception {
        ArrayList<student> Students = ReadFile();

        if (Students.isEmpty()) return;

        student top = Students.get(0);

        for (student s : Students) {
            if (s.getMarks() > top.getMarks()) {
                top = s;
            }
        }

        System.out.println("Topper: " + top);
    }

    // COUNT
    public void countStudents() throws Exception {
        ArrayList<student> Students = ReadFile();
        System.out.println("Total: " + Students.size());
    }

    // EXPORT TXT
    public void exportToTextFile() throws Exception {
        ArrayList<student> Students = ReadFile();

        BufferedWriter bw = new BufferedWriter(new FileWriter("students.txt"));

        for (student s : Students) {
            bw.write(s.toString());
            bw.newLine();
        }

        bw.close();
        System.out.println("Exported to TXT.");
    }

    // EXPORT EXCEL
    public void exportToExcel() throws Exception {

        ArrayList<student> Students = ReadFile();

        Workbook wb = new XSSFWorkbook();
        Sheet sheet = wb.createSheet("Students");

        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("ID");
        header.createCell(1).setCellValue("Name");
        header.createCell(2).setCellValue("Marks");

        int rowNum = 1;

        for (student s : Students) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(s.getID());
            row.createCell(1).setCellValue(s.getName());
            row.createCell(2).setCellValue(s.getMarks());
        }

        FileOutputStream fos = new FileOutputStream("students.xlsx");
        wb.write(fos);

        wb.close();
        fos.close();

        System.out.println("Excel exported.");
    }

    // EXPORT PDF
    public void exportToPDF() throws Exception {

        ArrayList<student> Students = ReadFile();

        Document doc = new Document();
        PdfWriter.getInstance(doc, new FileOutputStream("students.pdf"));

        doc.open();

        for (student s : Students) {
            doc.add(new Paragraph(s.toString()));
        }

        doc.close();

        System.out.println("PDF exported.");
    }
}