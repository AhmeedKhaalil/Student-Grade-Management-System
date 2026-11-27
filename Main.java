import java.util.Scanner;

public class Main {

    public static void displayNames(String[] name) {
        for (int i = 0; i < name.length; i++) {
            System.out.println(name[i]);
        }
    }

    public static void displayGrades(String[] name, double[][] stuGrade) {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.println(name[i] + " Subject " + (j + 1) + " = " + stuGrade[i][j]);
            }
            System.out.println();
        }
    }

    public static void searchStudent(Scanner scan, String[] name, double[][] stuGrade) {

        scan.nextLine();

        System.out.println("Enter Student Name:");
        String stuName = scan.nextLine();

        boolean found = false;

        for (int i = 0; i < 5; i++) {

            if (stuName.equalsIgnoreCase(name[i])) {

                System.out.println("Student Found: " + name[i]);

                for (int j = 0; j < 3; j++) {
                    System.out.println("Subject " + (j + 1) + " = " + stuGrade[i][j]);
                }

                found = true;
                break;
            }
        }

        if (found == false) {
            System.out.println("Student Not Found");
        }
    }

    public static void countPassedStudents(double[][] stuGrade) {

        int count = 0;

        for (int i = 0; i < 5; i++) {

            boolean passed = true;

            for (int j = 0; j < 3; j++) {

                if (stuGrade[i][j] < 50) {
                    passed = false;
                }
            }

            if (passed == true) {
                count++;
            }
        }

        System.out.println("Passed Students = " + count);
    }

    public static void showAverages(double[][] stuGrade) {

        for (int j = 0; j < 3; j++) {

            double sum = 0;

            for (int i = 0; i < 5; i++) {
                sum += stuGrade[i][j];
            }

            double avg = sum / 5;

            System.out.println("Average of Subject " + (j + 1) + " = " + avg);
        }
    }

    public static void showHighestGrades(double[][] stuGrade) {

        for (int j = 0; j < 3; j++) {

            double max = stuGrade[0][j];

            for (int i = 1; i < 5; i++) {

                if (stuGrade[i][j] > max) {
                    max = stuGrade[i][j];
                }
            }

            System.out.println("Highest Grade in Subject " + (j + 1) + " = " + max);
        }
    }

    public static void showLetterGrades(String[] name, double[][] stuGrade) {

        for (int i = 0; i < 5; i++) {

            System.out.println("Student: " + name[i]);

            for (int j = 0; j < 3; j++) {

                if (stuGrade[i][j] >= 85) {
                    System.out.println("Subject " + (j + 1) + " = A");
                }

                else if (stuGrade[i][j] >= 75) {
                    System.out.println("Subject " + (j + 1) + " = B");
                }

                else if (stuGrade[i][j] >= 65) {
                    System.out.println("Subject " + (j + 1) + " = C");
                }

                else if (stuGrade[i][j] >= 50) {
                    System.out.println("Subject " + (j + 1) + " = D");
                }

                else {
                    System.out.println("Subject " + (j + 1) + " = F");
                }
            }
        }
    }

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        String[] name = new String[5];

        for (int i = 0; i < name.length; i++) {
            System.out.println("Enter Name For Student " + (i + 1));
            name[i] = scan.nextLine();
        }

        double[][] stuGrade = new double[5][3];

        for (int i = 0; i < 5; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.println("Enter Grade:");
                stuGrade[i][j] = scan.nextDouble();

                while (stuGrade[i][j] < 0 || stuGrade[i][j] > 100) {

                    System.out.println("Invalid grade. Enter again:");
                    stuGrade[i][j] = scan.nextDouble();
                }
            }
        }

        int choice;

        do {

            System.out.println("1. Show All Students names.");
            System.out.println("2. Show all Students grades.");
            System.out.println("3. Search Student by name.");
            System.out.println("4. Count Passed Students.");
            System.out.println("5. Show Average for each subject.");
            System.out.println("6. Show Highest grade in each subject.");
            System.out.println("7. Show Letter Grades.");
            System.out.println("0. Exit");

            choice = scan.nextInt();

            switch (choice) {

                case 1:
                    displayNames(name);
                    break;

                case 2:
                    displayGrades(name, stuGrade);
                    break;

                case 3:
                    searchStudent(scan, name, stuGrade);
                    break;

                case 4:
                    countPassedStudents(stuGrade);
                    break;

                case 5:
                    showAverages(stuGrade);
                    break;

                case 6:
                    showHighestGrades(stuGrade);
                    break;

                case 7:
                    showLetterGrades(name, stuGrade);
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 0);

    }
}
