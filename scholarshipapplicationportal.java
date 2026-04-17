// Scholarship Application Portal - Java Console Project
// Works in VS Code (no frameworks required)

import java.util.*;

class Student {
    String name;
    String email;
    double marks;

    Student(String name, String email, double marks) {
        this.name = name;
        this.email = email;
        this.marks = marks;
    }
}

class ScholarshipPortal {
    static List<Student> applicants = new ArrayList<>();

    public static void applyScholarship(Scanner sc) {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();
        sc.nextLine();

        applicants.add(new Student(name, email, marks));
        System.out.println("Application submitted successfully!\n");
    }

    public static void viewApplicants() {
        if (applicants.isEmpty()) {
            System.out.println("No applications yet.\n");
            return;
        }

        System.out.println("--- Applicants List ---");
        for (Student s : applicants) {
            System.out.println("Name: " + s.name + ", Email: " + s.email + ", Marks: " + s.marks);
        }
        System.out.println();
    }

    public static void checkEligibility(Scanner sc) {
        System.out.print("Enter minimum marks for scholarship: ");
        double cutoff = sc.nextDouble();
        sc.nextLine();

        System.out.println("--- Eligible Students ---");
        for (Student s : applicants) {
            if (s.marks >= cutoff) {
                System.out.println(s.name + " is eligible.");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("=== Scholarship Portal ===");
            System.out.println("1. Apply for Scholarship");
            System.out.println("2. View Applicants");
            System.out.println("3. Check Eligibility");
            System.out.println("4. Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    applyScholarship(sc);
                    break;
                case 2:
                    viewApplicants();
                    break;
                case 3:
                    checkEligibility(sc);
                    break;
                case 4:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!\n");
            }
        }
    }
}
