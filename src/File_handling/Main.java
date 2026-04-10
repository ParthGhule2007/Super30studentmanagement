package File_handling;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {

        filehandling fl = new filehandling();
        Scanner sc = new Scanner(System.in);
        int ch = 0;

        while (ch != 12) {

            System.out.println("\n======== MENU ========");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Sort Students");
            System.out.println("7. Show Topper");
            System.out.println("8. Count Students");
            System.out.println("9. Export to Text File");
            System.out.println("10. Export to Excel");
            System.out.println("11. Export to PDF");
            System.out.println("12. Exit");

            System.out.print("Enter your choice: ");
            ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    fl.AddStudent(id, name, marks);
                    break;

                case 2:
                    fl.VeiwAllStudents();
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    int sid = sc.nextInt();
                    fl.SearchStudent(sid);
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    int uid = sc.nextInt();

                    System.out.println("1. Update Name");
                    System.out.println("2. Update Marks");
                    int choice = sc.nextInt();
                    sc.nextLine();

                    fl.updateStudent(uid, choice);
                    break;

                case 5:
                    System.out.print("Enter ID: ");
                    int did = sc.nextInt();
                    fl.deleteStudent(did);
                    break;

                case 6:
                    fl.sortStudents();
                    break;

                case 7:
                    fl.showTopper();
                    break;

                case 8:
                    fl.countStudents();
                    break;

                case 9:
                    fl.exportToTextFile();
                    break;

                case 10:
                    fl.exportToExcel();
                    break;

                case 11:
                    fl.exportToPDF();
                    break;

                case 12:
                    System.out.println("Exited System.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }
}