import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter positive number of students: ");
        int n = input.nextInt();
        while (n < 0) {
            System.out.println("Enter positive number of students:  ");
            n = input.nextInt();
        }
        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter your ID:");
            int id = input.nextInt();
            while (findStudent(students, id) != null) {
                System.out.print("ID already used, enter another ID: ");
                id = input.nextInt();
            }
            input.nextLine();
            System.out.print("Enter your name: ");
            String name = input.nextLine();
            double grade1;
            System.out.println("Enter math grade: ");
            grade1 = input.nextDouble();
            while (grade1 < 0 || grade1 >100) {
                System.out.println("Grade must be from 0 to 100, enter again: ");
                grade1=input.nextDouble();

            }

            double grade2;
            System.out.println("Enter science grade: ");
            grade2 = input.nextDouble();
            while (grade2 <0 || grade2> 100) {
                System.out.println("Grade must be from 0 to 100, enter again: ");
                grade2= input.nextDouble();

            }
            students[i] = new Student(id, name, grade1, grade2);
        }
        boolean exitStatus = false;
        do {
            showMenu();
            int choice = input.nextInt();
            switch (choice) {
                case 1:
                    displayAll(students);
                    break;
                case 2:
                    searchById(students, input);
                    break;
                case 3:
                    updateGrades(students, input);
                    break;
                case 4:
                    highestAverage(students);
                    break;
                case 5:
                    displayPassed(students);
                    break;
                case 6:
                    passFailTotals(students);
                    break;
                case 7:
                    displaySorted(students);
                    break;
                case 0:
                    exitStatus = true;
                    break;
                default:
                    System.out.println("Invalid option");
            }
        } while (!exitStatus);
    }

    static void showMenu() {
        System.out.println("Choose an Option from the Menu ");
        System.out.println("1.Display all");
        System.out.println("2.Search by ID");
        System.out.println("3.Update grades");
        System.out.println("4.Highest average");
        System.out.println("5.Display Passed students");
        System.out.println("6.Pass/Fail totals");
        System.out.println("7.Display sorted by average");
        System.out.println("0.Exit");
        System.out.print("Your choice is : ");
    }

    static Student findStudent(Student[] arr, int id) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null && arr[i].getId() == id) {
                return arr[i];
            }
        }
        return null;
    }

    static void displayAll(Student[] arr) {
        System.out.println("Number of registered students = " + Student.getStudentCount());
        for (int i = 0; i < arr.length; i++) {
            arr[i].displayInfo();
        }
    }

    static void searchById(Student[] arr, Scanner input) {
        System.out.print("Enter ID: ");
        int id = input.nextInt();
        Student s = findStudent(arr, id);
        if (s == null) {
            System.out.println("Student not found.");
        } else {
            s.displayInfo();
        }
    }

    static void updateGrades(Student[] arr, Scanner input) {
        System.out.print("Enter ID: ");
        int id = input.nextInt();
        Student s = findStudent(arr, id);

        if (s == null) {
            System.out.println("Student not found.");
        } else {
            double grade1;
            System.out.println("Enter new math grade: ");
            grade1 = input.nextDouble();
            while (grade1 < 0 || grade1 > 100) {
                System.out.println("Grade must be from 0 to 100, enter again: ");
                grade1 = input.nextDouble();
            }

            double grade2;
            System.out.println("Enter new science grade: ");
            grade2 = input.nextDouble();
            while (grade2 < 0 || grade2 > 100) {
                System.out.println("Grade must be from 0 to 100, enter again: ");
                grade2 = input.nextDouble();
            }

            s.setMathGrade(grade1);     // save the new math grade
            s.setScienceGrade(grade2);  // save the new science grade
        }
    }

    static void highestAverage(Student[] arr) {
        Student max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i].getAverage() > max.getAverage()) {
                max = arr[i];
            }
        }
        System.out.println("Student with the highest average is :");
        max.displayInfo();
    }

    static void displayPassed(Student[] arr) {
        boolean found = false;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].getAverage() >= 60) {
                arr[i].displayInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No students passed");
        }
    }

    static void passFailTotals(Student[] arr) {
        int passed = 0;
        int failed = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].getStatus().equals("Pass")) {
                passed++;
            } else {
                failed++;
            }
        }
        System.out.println("Passed: " + passed);
        System.out.println(" Failed:" + failed);
    }

    static void displaySorted(Student[] arr) {
        Student[] sorted = new Student[arr.length];
        for (int i = 0; i < arr.length; i++) {
            sorted[i] = arr[i];
        }
        for (int i = 0; i < sorted.length - 1; i++) {
            for (int j = 0; j < sorted.length - 1 - i; j++) {
                if (sorted[j].getAverage() < sorted[j + 1].getAverage()) {
                    Student temp = sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = temp;
                }
            }
        }
        System.out.println("Students sorted by highest average:");
        for (int i = 0; i < sorted.length; i++) {
            sorted[i].displayInfo();
        }

    }
}