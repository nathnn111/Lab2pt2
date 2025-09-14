import java.util.Scanner;

/**
 * Write a description of class progchall2pg106 here.
 *
 * @author Nathan Ocampo, nocampo005@student.sdccd.edu
 * @version v1.0
 * @since 9/12/2025
 */
public class prochall2 {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        
        char firstInitial, middleInitial, lastInitial;
        
        System.out.print("Type in your first name: ");
        String firstName = keyboard.nextLine();
        
        System.out.print("Type in your middle name: ");
        String middleName = keyboard.nextLine();
        
        System.out.print("Type in your last name: ");
        String lastName = keyboard.nextLine();
        
        firstInitial = firstName.charAt(0);
        middleInitial = middleName.charAt(0);
        lastInitial = lastName.charAt(0);
        
        System.out.println("\nMy name is: " + firstName + " " + middleName + " " + lastName);
        System.out.println("My initials are: " + firstInitial + middleInitial + lastInitial); 
    }
    }


    