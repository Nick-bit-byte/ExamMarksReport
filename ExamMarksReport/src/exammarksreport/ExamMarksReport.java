
package exammarksreport;


import java.util.Scanner;

public class ExamMarksReport {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Step 1: Declare constants
        final int NUM_STUDENTS = 3;
        final int NUM_TERMS = 4;

        String[] students = new String[NUM_STUDENTS];
        int[][] marks = new int[NUM_STUDENTS][NUM_TERMS];

        // Step 2: Get student names
        System.out.println("=== Enter Student Names ===");
        for (int i = 0; i < NUM_STUDENTS; i++) {
            System.out.print("Enter name of student " + (i + 1) + ": ");
            students[i] = input.nextLine();
        }

        // Step 3: Get marks for each student
        System.out.println("\n=== Enter Marks ===");
        for (int i = 0; i < NUM_STUDENTS; i++) {
            System.out.println("Entering marks for " + students[i] + ":");
            for (int j = 0; j < NUM_TERMS; j++) {
                System.out.print("Term " + (j + 1) + " mark: ");
                marks[i][j] = input.nextInt();
            }
        }

        // Step 4: Print marks table
        System.out.println("\nExam Marks Table:");
        System.out.print("Student\t");
        for (int t = 1; t <= NUM_TERMS; t++) {
            System.out.print("Term " + t + "\t");
        }
        System.out.println("Total");

        int[] studentTotals = new int[NUM_STUDENTS];
        for (int i = 0; i < NUM_STUDENTS; i++) {
            System.out.print(students[i] + "\t");
            int total = 0;
            for (int j = 0; j < NUM_TERMS; j++) {
                System.out.print(marks[i][j] + "\t");
                total += marks[i][j];
            }
            studentTotals[i] = total;
            System.out.println(total);
        }

        // Step 5: Calculate and display term averages
        double[] termAverages = new double[NUM_TERMS];
        for (int j = 0; j < NUM_TERMS; j++) {
            int sum = 0;
            for (int i = 0; i < NUM_STUDENTS; i++) {
                sum += marks[i][j];
            }
            termAverages[j] = sum / (double) NUM_STUDENTS;
        }

        System.out.print("Average\t");
        for (double avg : termAverages) {
            System.out.printf("%.2f\t", avg);
        }
        System.out.println();

        // Step 6: Summary Report
        System.out.println("\n--- Final Summary Report ---");
        for (int i = 0; i < NUM_STUDENTS; i++) {
            System.out.println(students[i] + " scored a total of " + studentTotals[i] + " marks.");
        }
        for (int j = 0; j < NUM_TERMS; j++) {
            System.out.printf("Average marks for Term %d: %.2f%n", j + 1, termAverages[j]);
        }

        input.close();
    }
}
