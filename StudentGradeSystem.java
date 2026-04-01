import java.util.Scanner;

class Student {
    String name;
    int mark1, mark2, mark3;
    double average;
    char grade;
    void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student Name: ");
        name = sc.nextLine();
        System.out.print("Enter marks in Subject 1: ");
        mark1 = sc.nextInt();
        System.out.print("Enter marks in Subject 2: ");
        mark2 = sc.nextInt();
        System.out.print("Enter marks in Subject 3: ");
        mark3 = sc.nextInt();
    }
    void calculate() {
        average = (mark1 + mark2 + mark3) / 3.0;
        if (average >= 80) {
            grade = 'A';
        } else if (average >= 60) {
            grade = 'B';
        } else if (average >= 40) {
            grade = 'C';
        } else {
            grade = 'F';
        }
    }
    void display() {
        System.out.println("\n--- Student Report ---");
        System.out.println("Name: " + name);
        System.out.println("Marks: " + mark1 + ", " + mark2 + ", " + mark3);
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);
    }
}
public class StudentGradeSystem {
    public static void main(String[] args) {
        Student s = new Student();

        s.input();
        s.calculate();
        s.display();
    }
}
