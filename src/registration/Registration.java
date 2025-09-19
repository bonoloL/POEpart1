/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package registration;
import java.util.Scanner;
/**
 *
 * @author MY PC
 */
public class Registration {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         Scanner input = new Scanner(System.in);

        // === Registration ===
        System.out.println("=== Registration ===");
        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        System.out.print("Enter cell number (e.g. +27831234567): ");
        String cellNumber = input.nextLine();

        // Create the Login object
        Login user = new Login(username, password, cellNumber);

        // Check registration result
        String registrationResult = user.checkRegisterUser();
        System.out.println(registrationResult);

        // If registration failed, stop the program
        if (!registrationResult.equals("Registration successful!")) {
            System.out.println("Please restart the program and try again.");
            input.close();
            return;
        }

        // === Login ===
        System.out.println("\n=== Login ===");
        System.out.print("Enter username: ");
        String loginUsername = input.nextLine();

        System.out.print("Enter password: ");
        String loginPassword = input.nextLine();

        boolean loginSuccess = user.loginUser(loginUsername, loginPassword);
      System.out.println(user.returnLoginStatus(loginSuccess));

        input.close();
    }
}
  
    

