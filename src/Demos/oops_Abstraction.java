//LoanApp
package Demos;
abstract class Loan {

 abstract void checkEligibility(int creditScore);
 abstract void calculateEMI(double amount);
 abstract double addInt(double amount);

 void applyLoan() {
     System.out.println("Loan application submitted");
 }
}

class HomeLoan extends Loan {
//child1
 void checkEligibility(int creditScore) {
     if (creditScore >= 750) {
         System.out.println("Eligibility check passed");
     } else {
         System.out.println("Eligibility check failed");
     }
 }
//child2
 void calculateEMI(double amount) {
     System.out.println("EMI calculated");
 }
 //child3
 double addInt(double amount) {
	 
 double addInt= amount*0.08;
 System.out.println("intrest added:"+addInt);
 return amount*addInt;
}
}
//main
public class oops_Abstraction {
 public static void main(String[] args) {

     Loan loan = new HomeLoan();   
     loan.applyLoan();
     loan.checkEligibility(780);
     loan.calculateEMI(2000000);
     loan.addInt(2000);
     System.out.println("Loan approved");
 }
}
