/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gradingsystem;

import java.util.Scanner;

/**
 *
 * @author Phillimon
 */
public class GradingSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int studentMark;
        String grade;
        String switchGrade;

        for (int i = 1; i <= 4; i++) {
            System.out.print("Enter a mark for student " + i + ": ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                sc.next();
                i--;
                continue;
            }

            studentMark = sc.nextInt();

            if (studentMark == -1) {
                System.out.println("Exiting early...");
                break;
            }

            if (studentMark < 0 || studentMark > 100) {
                System.out.println("Input out of range. Please enter a mark between 0 and 100.");
                i--;
                continue;
            }

            if (studentMark >= 75) {
                grade = "passed with distinction";
            } else if (studentMark >= 50) {
                grade = "passed";
            } else {
                grade = "fail";
            }

            switch (studentMark / 10) {
                case 10:
                case 9:
                case 8:
                case 7:
                    switchGrade = "passed with distinction";
                    break;
                case 6:
                case 5:
                    switchGrade = "passed";
                    break;
                default:
                    switchGrade = "fail";
            }

            System.out.println("Result: " + switchGrade);
        }

        System.out.println("Grading complete!");
        sc.close();
    }
}
