package javaproject;
import java.util.*;
class Student {
    int id;
    String name;
    int marks;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println(id + " | " + name + " | " + marks);
    }
}


public class JavaProject {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();
        HashMap<Integer, Integer> marksMap = new HashMap<>();

        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice;

            try {
                choice = sc.nextInt();
            } catch (Exception e) {
                System.out.println("❌ Invalid input!");
                sc.nextLine();
                continue;
            }

            if (choice == 1) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();

                if (marksMap.containsKey(id)) {
                    System.out.println("❌ Student with this ID already exists");
                    continue;
                }

                sc.nextLine();
                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Marks: ");
                int marks = sc.nextInt();

                Student s = new Student(id, name, marks);
                students.add(s);
                marksMap.put(id, marks);

                System.out.println("✅ Student Added Successfully");

            } 
            else if (choice == 2) {
                if (students.isEmpty()) {
                    System.out.println("❌ No students found");
                } else {
                    System.out.println("\nID | NAME | MARKS");
                    for (Student s : students) {
                        s.display();
                    }
                }
            } 
            else if (choice == 3) {
                System.out.print("Enter ID to search: ");
                int id = sc.nextInt();

                boolean found = false;
                for (Student s : students) {
                    if (s.id == id) {
                        System.out.println("✅ Student Found:");
                        s.display();
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    System.out.println("❌ Student not found");
                }
            } 
            else if (choice == 4) {
                System.out.println("🚀 Program Ended. Best of Luck!");
                break;
            } 
            else {
                System.out.println("❌ Wrong choice");
            }
        }
        sc.close();
    }
}