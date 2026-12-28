//1package studentmng;

import java.util.Scanner;
public class Studentmng {

    /**
     * @param args the command line arguments
     */
  
    public static void main(String[] args) {
        // TODO code application logic here
         Scanner sc = new Scanner(System.in);

        int ch;
        
        do {
            system.clearScreen();
            
            // Display main menu
            System.out.println("\n========================================");
            System.out.println("     STUDENT RECORD MANAGEMENT SYSTEM   ");
            System.out.println("========================================");
            System.out.println("  1. Add Student                        ");
            System.out.println("  2. View All Students                  ");
            System.out.println("  3. Search Student                     ");
            System.out.println("  4. Update Student                     ");
            System.out.println("  5. Delete Student                     ");
            System.out.println("  6. Exit                               ");
            System.out.println("========================================");
            System.out.print("Choice: ");
            ch = sc.nextInt();
            
            switch(ch) {
                case 1 -> system.add();
                case 2 -> system.view();
                case 3 -> system.search();
                case 4 -> system.update();
                case 5 -> system.del();
                case 6 -> System.out.println("\nGoodbye!");
                default -> {
                    System.out.println("\nInvalid!");
                    System.out.print("Press Enter...");
                    sc.nextLine();
                    sc.nextLine();
                }
            }
            
        } while(ch != 6);
        
        sc.close();
   
    }
   
}
