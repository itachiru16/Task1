import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    double grade;

    Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }
}

public class StudentGradeTracker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        
        System.out.println("===== Student Grade Tracker =====");
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline
        
        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1) + ":");
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Grade: ");
            double grade = sc.nextDouble();
            sc.nextLine(); // consume newline
            students.add(new Student(name, grade));
        }

        // Calculate stats
        double total = 0;
        double highest = students.get(0).grade;
        double lowest = students.get(0).grade;
        String highestName = students.get(0).name;
        String lowestName = students.get(0).name;

        for (Student s : students) {
            total += s.grade;
            if (s.grade > highest) {
                highest = s.grade;
                highestName = s.name;
            }
            if (s.grade < lowest) {
                lowest = s.grade;
                lowestName = s.name;
            }
        }

        double average = total / n;

        // Display Summary
        System.out.println("\n===== Summary Report =====");
        System.out.printf("Average Grade: %.2f%n", average);
        System.out.println("Highest Grade: " + highest + " ( " + highestName + " )");
        System.out.println("Lowest Grade: " + lowest + " ( " + lowestName + " )");
        
        System.out.println("\nAll Students:");
        for (Student s : students) {
            System.out.println(s.name + " - " + s.grade);
        }

        sc.close();
    }
}
