package core.concepts;                 // [1] Declares the package this class belongs to.

import java.util.Scanner;              // [2] Imports Scanner for reading input from the keyboard.

public class BioData {                 // [3] Starts the class block named BioData.

    public static void main(String[] args) {   // [4] Main method: JVM starts executing the program here.
        Scanner in = new Scanner(System.in);   // [5] Creates a Scanner object 'in' to read from System.in (keyboard).

        // --- Memory reservation (variable declarations) ---
        String name;                           // [6] Stores the full name.
        int age;                               // [7] Stores age as an integer.
        char gender;                           // [8] Stores gender as a single character (M/F).

        // --- Getting input from user ---
        System.out.println("Enter your Full Name:");
        name = in.nextLine();                  // [9] Reads the full name.

        System.out.println("Enter your Age:");
        age = in.nextInt();                    // [10] Reads an integer from input.

        System.out.println("Enter your Gender (M/F):");
        gender = in.next().charAt(0);          // [11] Reads a single character for gender.

        // --- Printing the bio-data back to the user ---
        System.out.println("\n---- Bio Data ----");
        System.out.println("Name: " + name);  
        System.out.println("Age: " + age);

        // --- Gender output without if ---
        String genderText = (gender == 'M' ) ? "Male" 
                           : (gender == 'F') ? "Female" 
                           : "Others";

        System.out.println("Gender: " + genderText);   // [12] Prints gender description.

        in.close();   // [13] Closes the Scanner (good practice).
    }
}
