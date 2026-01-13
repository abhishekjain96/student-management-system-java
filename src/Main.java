import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add Student");
            System.out.println("2.View Students");
            System.out.println("3.Update Student");
            System.out.println("4.Delete Student");
            System.out.println("5.Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Name: ");
                    String name = sc.next();
                    System.out.print("Email: ");
                    String email = sc.next();
                    System.out.print("Course: ");
                    String course = sc.next();
                    dao.addStudent(new Student(name, email, course));
                    break;

                case 2:
                    dao.viewStudents();
                    break;

                case 3:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    System.out.print("Name: ");
                    name = sc.next();
                    System.out.print("Email: ");
                    email = sc.next();
                    System.out.print("Course: ");
                    course = sc.next();
                    dao.updateStudent(new Student(id, name, email, course));
                    break;

                case 4:
                    System.out.print("ID: ");
                    id = sc.nextInt();
                    dao.deleteStudent(id);
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}
