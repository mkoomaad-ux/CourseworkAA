/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package gradingcalculator;

/**
 *
 * @author mohamed
 */
import java.util.Scanner;

public class Gradingcalculator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int studentCount = 1;

        // Grade counters
        int g1 = 0, g2 = 0, g3 = 0, g4 = 0, g5 = 0, g6 = 0, g7 = 0, g8 = 0, g9 = 0;

        while (studentCount <= 5) {
            System.out.print("Enter score for student " + studentCount + " (0 - 100): ");
            int score = input.nextInt();

            int grade = 0;
            String remark = "";

            if (score >= 80 && score <= 100) {
                grade = 1;
                remark = "D1";
                g1++;
            } else if (score >= 75 && score <= 79) {
                grade = 2;
                remark = "D2";
                g2++;
            } else if (score >= 66 && score <= 74) {
                grade = 3;
                remark = "C3";
                g3++;
            } else if (score >= 60 && score <= 65) {
                grade = 4;
                remark = "C4";
                g4++;
            } else if (score >= 50 && score <= 59) {
                grade = 5;
                remark = "C5";
                g5++;
            } else if (score >= 45 && score <= 49) {
                grade = 6;
                remark = "C6";
                g6++;
            } else if (score >= 35 && score <= 44) {
                grade = 7;
                remark = "P7";
                g7++;
            } else if (score >= 30 && score <= 34) {
                grade = 8;
                remark = "P8";
                g8++;
            } else if (score >= 0 && score <= 29) {
                grade = 9;
                remark = "F";
                g9++;
            } else {
                System.out.println("Invalid score! Please enter between 0 and 100.");
                continue;
            }

            // Display each student's result (column style)
            System.out.println("\nStudent " + studentCount);
            System.out.println("Score  : " + score);
            System.out.println("Grade  : " + grade);
            System.out.println("Remark : " + remark);
            System.out.println("-----------------------------------");

            studentCount++;
        }

        // Final Grade Summary (exact format you requested)
        System.out.println("\n===== FINAL GRADE SUMMARY =====");
        System.out.println("Grade 1 -> " + g1 + " student(s)");
        System.out.println("Grade 2 -> " + g2 + " student(s)");
        System.out.println("Grade 3 -> " + g3 + " student(s)");
        System.out.println("Grade 4 -> " + g4 + " student(s)");
        System.out.println("Grade 5 -> " + g5 + " student(s)");
        System.out.println("Grade 6 -> " + g6 + " student(s)");
        System.out.println("Grade 7 -> " + g7 + " student(s)");
        System.out.println("Grade 8 -> " + g8 + " student(s)");
        System.out.println("Grade 9 -> " + g9 + " student(s)");
    }
}
