//package studentmng;

import java.util.Scanner;
public class Student {
    Scanner sc = new Scanner(System.in);
    String name, regNo, course, phone;
    int age;
    
    // Method to input student details from user
    void input() {
        System.out.print("Enter Name: ");
        sc.nextLine();  // Clear buffer
        name = sc.nextLine();
        
        System.out.print("Enter Age: ");
        age = sc.nextInt();
        
        System.out.print("Enter Registration No: ");
        sc.nextLine();  // Clear buffer
        regNo = sc.nextLine();
        
        System.out.print("Enter Course: ");
        course = sc.nextLine();
        
        System.out.print("Enter Phone: ");
        phone = sc.nextLine();
    }
      // Method to display student in table format
    void display(int num) {
        System.out.printf("| %-3d | %-12s | %-18s | %-3d | %-12s | %-12s |\n",
                         num, regNo, name, age, course, phone);
                        }
                        
}
   
