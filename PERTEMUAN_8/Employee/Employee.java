package Employee;

import java.util.Scanner;

// Super Class
class Employee {
    int salary;
}

// Sub Class 1
class Lecturer extends Employee {
    int benefits;
}

// Sub Class 2
class Staff extends Employee {
    int overtime;
}

// Sub Class 3
class Security extends Employee {
    int shiftAllowance;
}

// Main Class
class main1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        // Lecturer
        Lecturer e1 = new Lecturer();
        System.out.println("=== Lecturer ===");
        System.out.print("Salary: ");
        e1.salary = sc.nextInt();
        System.out.print("Benefit : ");
        e1.benefits = sc.nextInt();

        // Staff
        Staff e2 = new Staff();
        System.out.println("\n=== Staff ===");
        System.out.print("Salary: ");
        e2.salary = sc.nextInt();
        System.out.print("Overtime: ");
        e2.overtime = sc.nextInt();

        // Security
        Security e3 = new Security();
        System.out.println("\n=== Security ===");
        System.out.print("Salary: ");
        e3.salary = sc.nextInt();
        System.out.print("Shift Allowance: ");
        e3.shiftAllowance = sc.nextInt();

        // Tampilkan hasil
        System.out.println("\n=== HASIL ===");
        System.out.println("Lecturer in UEU");
        System.out.println("Salary: " + e1.salary);
        System.out.println("Benefit : " + e1.benefits);

        System.out.println("\nStaff in UEU");
        System.out.println("Salary: " + e2.salary);
        System.out.println("Overtime: " + e2.overtime);

        System.out.println("\nSecurity in UEU");
        System.out.println("Salary: " + e3.salary);
        System.out.println("Shift Allowance : " + e3.shiftAllowance);
    }
}
