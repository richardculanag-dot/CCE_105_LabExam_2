package shesh;

import java.util.*;

public class CulanagLabExam {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        ERQueue er = new ERQueue();
        
        while (true) { 
            System.out.println("\nEmergency Room Menu");
            System.out.println("1. Add new patient");
            System.out.println("2. Treat next patient");
            System.out.println("3. Display queue");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); 
            
            
            if (choice == 1) {
                System.out.print("Enter patient name: ");
                String name = sc.nextLine();
                System.out.print("Enter priority (1=Highest, 4=Lowest): ");
                int priority = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter condition: ");
                String condition = sc.nextLine();
                System.out.print("Enter arrival time (hh:mm): ");
                String time = sc.nextLine();
                er.arrive(name, priority, condition, time);
                System.out.println("Patient added successfully.");
            	
            } else if (choice == 2) {
                er.treatNext();

            } else if (choice == 3) {
                er.displayQueue();

            } else if (choice == 4) {
                System.out.println("Exiting...");
                break;

            } else {
                System.out.println("Invalid choice, please try again.");
                
            }
        }
        sc.close();
    }
}
		
		
	

	
