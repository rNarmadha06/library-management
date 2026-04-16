package com.library;
import java.util.*;
class User {
 String name;
 int id;
 int books;
 int days;
 static final int ALLOWED_DAYS = 7;
 static final int FINE_PER_DAY = 10;
 User(String name, int id, int books, int days) {
 this.name = name;
 this.id = id;
 this.books = books;
 this.days = days;
 }
 int calculateFine() {
 if (days > ALLOWED_DAYS) {
 return (days - ALLOWED_DAYS) * FINE_PER_DAY;
 }
 return 0;
 }
}
public class App {
 public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 System.out.println("Enter Name:");
 String name = sc.next();
 System.out.println("Enter ID:");
 int id = sc.nextInt();
 System.out.println("Enter number of books:");
 int books = sc.nextInt();
 System.out.println("Enter number of days:");
 int days = sc.nextInt();
 User user = new User(name, id, books, days);
 System.out.println("\n--- User Details ---");
 System.out.println("Name: " + user.name);
 System.out.println("ID: " + user.id);
 System.out.println("Books Issued: " + user.books);
 System.out.println("Days: " + user.days);
 int fine = user.calculateFine();
 if (fine > 0) {
 System.out.println("Late Fine: ₹" + fine);
 } else {
 System.out.println("No Fine");
 }
 }
 System.out.println("changes made");
}
}
