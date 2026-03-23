package weekone;

import java.util.Scanner;

//If-else , Switch
public class ConditionalStmts {

    public static void main(String[] args) {
        // If - checks one condition after other then,finally else is executed

        Scanner s = new Scanner(System.in);
        System.out.println("Enter marks");
        int marks = s.nextInt();

        if(marks>=90){
            System.out.println("Grade A");
        } else if (marks>=75) {
            System.out.println("Grade B");
        } else if (marks>=35) {
            System.out.println("Grade C");
        }
        else {
            System.out.println("Grade F");
        }





        System.out.println("Prime , Netflix, SonyLiv, Crunchyroll, JioHotstar");
        char option = Character.toUpperCase(s.next().charAt(0));

        switch(option){
            case 'P':
                System.out.println("Prime Launching...");
                break;
            case 'N':
                System.out.println("Netflix Launching...");
                break;
            case 'S':
                System.out.println("SonyLiv Launching...");
                break;
            case 'C':
                System.out.println("Crunchyroll Launching...");
                break;
            case 'J':
                System.out.println("JioHotstar Launching...");
                break;
            default:
                System.out.println("Default App Launching...");
        }


    }
}
