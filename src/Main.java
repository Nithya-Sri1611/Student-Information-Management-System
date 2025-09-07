import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Student Information Management ===");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Roll No: ");
                    int rollNo = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();
                    dao.addStudent(new Student(rollNo, name, dept, email));
                    break;

                case 2:
                    dao.viewStudents();
                    break;

                case 3:
                    System.out.print("Enter Roll No to Update: ");
                    int r = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter New Name: ");
                    String n = sc.nextLine();
                    System.out.print("Enter New Department: ");
                    String d = sc.nextLine();
                    System.out.print("Enter New Email: ");
                    String e = sc.nextLine();
                    dao.updateStudent(new Student(r, n, d, e));
                    break;

                case 4:
                    System.out.print("Enter Roll No to Delete: ");
                    int del = sc.nextInt();
                    dao.deleteStudent(del);
                    break;

                case 5:
                    System.out.println("👋 Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}