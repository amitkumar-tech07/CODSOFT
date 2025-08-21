/* 🧮 Task 2 — Student Grade Calculator
Requirement: Take marks (out of 100), calculate total, average %, and grade; display neatly.*/

import java.util.*;

public class StudentGradeCalculator {

    static class Result {
        int total;
        double average;
        char grade;
    }

    public static void main(String[] args) {
        System.out.println("📘 Student Grade Calculator");
        try (Scanner sc = new Scanner(System.in)) {
            int subjects = readInt(sc, "How many subjects? ", 1, 20);

            List<Integer> marks = new ArrayList<>();
            for (int i = 1; i <= subjects; i++) {
                int m = readInt(sc, "Enter marks for Subject " + i + " (0-100): ", 0, 100);
                marks.add(m);
            }

            Result r = evaluate(marks);

            System.out.println("\n===== Report Card =====");
            System.out.println("Subjects        : " + subjects);
            System.out.println("Marks           : " + marks);
            System.out.println("Total           : " + r.total);
            System.out.printf ("Average %%       : %.2f%%\n", r.average);
            System.out.println("Grade           : " + r.grade);
            System.out.println("=======================");
        }
    }

    private static Result evaluate(List<Integer> marks) {
        Result r = new Result();
        r.total = marks.stream().mapToInt(Integer::intValue).sum();
        r.average = r.total * 1.0 / marks.size();

        // Clear and simple grade bands (customizable)
        if (r.average >= 90)      r.grade = 'A';
        else if (r.average >= 80) r.grade = 'B';
        else if (r.average >= 70) r.grade = 'C';
        else if (r.average >= 60) r.grade = 'D';
        else                      r.grade = 'F';

        return r;
    }

    private static int readInt(Scanner sc, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String raw = sc.nextLine().trim();
            try {
                int val = Integer.parseInt(raw);
                if (val < min || val > max) {
                    System.out.println("Enter a value between " + min + " and " + max + ".");
                    continue;
                }
                return val;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
            }
        }
    }
}
