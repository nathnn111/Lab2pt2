import java.util.Scanner;
/**
 * Write a description of class progchall2pg106 here.
 *
 * @author Nathan Ocampo, nocampo005@student.sdccd.edu
 * @version v1.0
 * @since 9/12/2025
 */
public class prochall12 {
    public static void main (String[] args){
        Scanner keyboard = new Scanner(System.in);
        
        System.out.print("Enter a city: ");
        String city = keyboard.nextLine();
        
        System.out.println("The city entered has: " + city.length() + " chars");
        System.out.println("Upper case: " + city.toUpperCase());
        System.out.println("Lower case: " + city.toLowerCase());
        System.out.println("First character: " + city.charAt(0));
    }
    }
