//University App
package Demos;

class User {
 void login() {
     System.out.println("User logged in");
 }
 void logout() {
     System.out.println("User logged out");
 }

 void updateProfile() {
     System.out.println("Profile updated");
 }
}

class Student extends User {
 void registerCourse() {
     System.out.println("Courses successfully registered");
 }

 void viewGrades() { }

 void payFees() { }
}

class TeachingStaff extends User {
 void uploadMarks() {
     System.out.println("Marks uploaded successfully");
 }

 void createAssignment() { }

 void takeAttendance() { }
}

class NonTeachingStaff extends User {
 void approveLeave() {
     System.out.println("Leave approved successfully");
 }

 void managePayroll() { }

 void maintainRecords() { }
}

public class oops_inheretance {
 public static void main(String[] args) {

     Student s = new Student();
     TeachingStaff t = new TeachingStaff();
     NonTeachingStaff n = new NonTeachingStaff();

     s.login();
     s.registerCourse();

     t.uploadMarks();

     n.approveLeave();
 }
}

