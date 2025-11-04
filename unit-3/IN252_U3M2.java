/*
 *
 * Purdue Global University
 * IN252 - Software Development Concepts Using Java
 * Unit 3 Assignment / Module 2 Competency Assessment
 *
 * Using Repetition Structures
 *
 *  KALEB FRANKEN
 * 
 * IN252_U3M2.java
 *
 */

import java.util.Scanner;

public class Franken {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            section1(scanner);
            section2();
            section3(scanner);
            scanner.close();
        }
    }

    private static void section1(Scanner scanner){
        // Section 1 Training Data Processing //1
        System.out.println("Enter number of samples:");
        int i = Integer.parseInt(scanner.nextLine()); //2
        int classTotal = 0;

        int k = i;
        while (k > 0){ //3
            System.err.println("Enter Sample: ");
            classTotal = classTotal + Integer.parseInt(scanner.nextLine());
            k = k-1;
        }
        System.out.println("Average: " + (classTotal/i));
    }

    private static void section2(){
        // Section 2 Neural Network Layer Pattern
            int k = 5;
            int i = 0;

        while (k >= 1){
            while (i <= 10) { 
                System.out.println(String.format("k: %d i: %d", k, i));
                i = i + 2;
            }
        k--;
        i = 0;
        }
    }

    private static void section3(Scanner scanner){
        //Iterative Model Training
        double loss = 0.0;
        while (true){
            System.out.println("Enter loss value: (-1 to end)");
            String userInput = scanner.nextLine();
            if (userInput.equals("-1")){
                break;
            }
            else {
                loss = loss + Double.parseDouble(userInput);
            }
        }
        System.out.println("Final cumulative loss: " + loss);
    }

}