package Demos;
import java.util.*;

///////Problem Statement:
//You are developing a simple Student Record Management program in Java using a collection. 
//The program must store student details such as Roll Number and Name using an ArrayList 
//(for example, as key–value style pairs like Roll No → Name). 
//The system should provide options to:
//Add a new student (roll number and name) into the list
//Update an existing student’s name using the roll number
//Delete a student record using the roll number
//Display all student records currently stored
//If the user tries to update or delete a roll number that does not exist in the collection, 
//the program should display a simple message like “Student not found” and continue running.

class Students {
    int rollNo;
    String name;

    Students(int rollNo, String name) {
        this.rollNo= rollNo;
        this.name= name;
    }
}

public class demo4 {

    static ArrayList<Students> stud = new ArrayList<>();
    static void addStudent(int rollNo, String name) {
        stud.add(new Students(rollNo, name));
        System.out.println("Student added successfully");
    }

   
    static void updateStudent(int rollNo, String newName) {
        for (Students s : stud) {
            if (s.rollNo == rollNo) {
                s.name = newName;
                System.out.println("Student updated successfully");
                return;
            }
        }
        System.out.println("Student not found");
    }


    static void deleteStudent(int rollNo) {
        for (int i = 0; i < stud.size(); i++) {
            if (stud.get(i).rollNo == rollNo) {
                stud.remove(i);
                System.out.println("Student deleted successfully");
                return;
            }
        }
        System.out.println("Student not found");
    }

    static void displayStudents() {
        if (stud.isEmpty()) {
            System.out.println("No student records available");
            return;
        }

        System.out.println("Student Records:");
        for (Students s : stud) {
            System.out.println("Roll No:"+ s.rollNo +"Name:"+s.name);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1.Add 2.Update 3.Delete 4.Display 5.Exit");
            System.out.print("Enter choice:");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Roll No:");
                    int r1 = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name:");
                    String n1 = sc.nextLine();
                    addStudent(r1, n1);
                    break;

                case 2:
                    System.out.print("Enter Roll No to update:");
                    int r2 = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter New Name:");
                    String n2 = sc.nextLine();
                    updateStudent(r2, n2);
                    break;

                case 3:
                    System.out.print("Enter Roll No to delete:");
                    int r3 = sc.nextInt();
                    deleteStudent(r3);
                    break;

                case 4:
                    displayStudents();
                    break;

                case 5:
                    System.out.println("Exiting program");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 5);

      
    }
}
