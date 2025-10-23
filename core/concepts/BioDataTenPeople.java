package core.concepts;

import java.util.Scanner;

public class BioDataTenPeople {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Person 1
        System.out.println("Enter Full Name (Person 1):");
        String name1 = in.nextLine();
        System.out.println("Enter Age (Person 1):");
        int age1 = in.nextInt();
        System.out.println("Enter Gender (M/F) (Person 1):");
        char gender1 = in.next().charAt(0);
        in.nextLine(); // consume leftover newline

        // Person 2
        System.out.println("Enter Full Name (Person 2):");
        String name2 = in.nextLine();
        System.out.println("Enter Age (Person 2):");
        int age2 = in.nextInt();
        System.out.println("Enter Gender (M/F) (Person 2):");
        char gender2 = in.next().charAt(0);
        in.nextLine();

        // Person 3
        System.out.println("Enter Full Name (Person 3):");
        String name3 = in.nextLine();
        System.out.println("Enter Age (Person 3):");
        int age3 = in.nextInt();
        System.out.println("Enter Gender (M/F) (Person 3):");
        char gender3 = in.next().charAt(0);
        in.nextLine();

        // Person 4
        System.out.println("Enter Full Name (Person 4):");
        String name4 = in.nextLine();
        System.out.println("Enter Age (Person 4):");
        int age4 = in.nextInt();
        System.out.println("Enter Gender (M/F) (Person 4):");
        char gender4 = in.next().charAt(0);
        in.nextLine();

        // Person 5
        System.out.println("Enter Full Name (Person 5):");
        String name5 = in.nextLine();
        System.out.println("Enter Age (Person 5):");
        int age5 = in.nextInt();
        System.out.println("Enter Gender (M/F) (Person 5):");
        char gender5 = in.next().charAt(0);
        in.nextLine();

        // Person 6
        System.out.println("Enter Full Name (Person 6):");
        String name6 = in.nextLine();
        System.out.println("Enter Age (Person 6):");
        int age6 = in.nextInt();
        System.out.println("Enter Gender (M/F) (Person 6):");
        char gender6 = in.next().charAt(0);
        in.nextLine();

        // Person 7
        System.out.println("Enter Full Name (Person 7):");
        String name7 = in.nextLine();
        System.out.println("Enter Age (Person 7):");
        int age7 = in.nextInt();
        System.out.println("Enter Gender (M/F) (Person 7):");
        char gender7 = in.next().charAt(0);
        in.nextLine();

        // Person 8
        System.out.println("Enter Full Name (Person 8):");
        String name8 = in.nextLine();
        System.out.println("Enter Age (Person 8):");
        int age8 = in.nextInt();
        System.out.println("Enter Gender (M/F) (Person 8):");
        char gender8 = in.next().charAt(0);
        in.nextLine();

        // Person 9
        System.out.println("Enter Full Name (Person 9):");
        String name9 = in.nextLine();
        System.out.println("Enter Age (Person 9):");
        int age9 = in.nextInt();
        System.out.println("Enter Gender (M/F) (Person 9):");
        char gender9 = in.next().charAt(0);
        in.nextLine();

        // Person 10
        System.out.println("Enter Full Name (Person 10):");
        String name10 = in.nextLine();
        System.out.println("Enter Age (Person 10):");
        int age10 = in.nextInt();
        System.out.println("Enter Gender (M/F) (Person 10):");
        char gender10 = in.next().charAt(0);

        // ---- Printing all biodata ----
        System.out.println("\n---- Bio Data ----");
        System.out.println("1. " + name1 + " | Age: " + age1 + " | Gender: " + gender1);
        System.out.println("2. " + name2 + " | Age: " + age2 + " | Gender: " + gender2);
        System.out.println("3. " + name3 + " | Age: " + age3 + " | Gender: " + gender3);
        System.out.println("4. " + name4 + " | Age: " + age4 + " | Gender: " + gender4);
        System.out.println("5. " + name5 + " | Age: " + age5 + " | Gender: " + gender5);
        System.out.println("6. " + name6 + " | Age: " + age6 + " | Gender: " + gender6);
        System.out.println("7. " + name7 + " | Age: " + age7 + " | Gender: " + gender7);
        System.out.println("8. " + name8 + " | Age: " + age8 + " | Gender: " + gender8);
        System.out.println("9. " + name9 + " | Age: " + age9 + " | Gender: " + gender9);
        System.out.println("10. " + name10 + " | Age: " + age10 + " | Gender: " + gender10);

        in.close();
    }
}
