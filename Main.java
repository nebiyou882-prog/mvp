import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        School school = new School();

        int choice;

        do {
            System.out.println("\n===== SCHOOL MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Add Teacher");
            System.out.println("3. Display All People");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter student name: ");
                    String sName = input.nextLine();

                    System.out.print("Enter student age: ");
                    int sAge = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter student ID: ");
                    String studentId = input.nextLine();

                    Student student = new Student(sName, sAge, studentId);
                    school.addPerson(student);

                    System.out.println("Student added successfully.");
                    break;

                case 2:
                    System.out.print("Enter teacher name: ");
                    String tName = input.nextLine();

                    System.out.print("Enter teacher age: ");
                    int tAge = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter subject: ");
                    String subject = input.nextLine();

                    Teacher teacher = new Teacher(tName, tAge, subject);
                    school.addPerson(teacher);

                    System.out.println("Teacher added successfully.");
                    break;

                case 3:
                    school.displayAllPeople();
                    break;

                case 4:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 4);

        input.close();
    }
}

