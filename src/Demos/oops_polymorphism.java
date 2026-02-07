//ECommerceApp
package Demos;
class Customer {
 double calculateDiscount(double amount) {
     return amount;
 }
}

class RegularCustomer extends Customer {
 @Override
 double calculateDiscount(double amount) {
     System.out.println("Regular discount applied");
     return amount * 0.95;
 }
}
class PremiumCustomer extends Customer {
 @Override
 double calculateDiscount(double amount) {
     System.out.println("Premium discount applied");
     System.out.println("Additional coupon discount applied");
     return amount * 0.85;
 }
}

class CorporateCustomer extends Customer {
 @Override
 double calculateDiscount(double amount) {
     System.out.println("Corporate discount applied");
     return amount * 0.80;
 }
}

public class oops_polymorphism {
 public static void main(String[] args) {

     Customer customer = new PremiumCustomer(); 
     double orderAmount = 10000;

     double finalAmount = customer.calculateDiscount(orderAmount);
     System.out.println("Final payable amount: ₹" + finalAmount);
 }
}
