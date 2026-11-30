
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentPerformanceAnalyzer {

    // Represents a student's academic record
    static class Student {
        private String name;
        private List<Double> marks;

        public Student(String name, List<Double> marks) {
            this.name = name;
            this.marks = new ArrayList<>(marks);
        }

        public String getName() {
            return name;
        }

        public List<Double> getMarks() {
            return marks;
        }
    }

    // Calculates the average marks
    public static double calculateAverage(List<Double> marks) {
        if (marks == null || marks.isEmpty()) {
            return 0.0;
        }

        double total = 0;

        for (double mark : marks) {
            total += mark;
        }

        return total / marks.size();
    }

    // Determines the student's grade
    public static String determineGrade(double average) {
        if (average >= 80) {
            return "A";
        } else if (average >= 70) {
            return "B";
        } else if (average >= 60) {
            return "C";
        } else if (average >= 50) {
            return "D";
        } else {
            return "E";
        }
    }

    // Detects performance trends across assessments
    public static String detectTrend(List<Double> marks) {
        if (marks == null || marks.size() < 2) {
            return "Insufficient data to detect trend";
        }

        int increasing = 0;
        int decreasing = 0;
        int stable = 0;

        for (int i = 1; i < marks.size(); i++) {
            double difference = marks.get(i) - marks.get(i - 1);

            if (difference > 2) {
                increasing++;
            } else if (difference < -2) {
                decreasing++;
            } else {
                stable++;
            }
        }

        if (increasing > decreasing && increasing > stable) {
            return "Improving";
        } else if (decreasing > increasing && decreasing > stable) {
            return "Declining";
        } else {
            return "Stable or fluctuating";
        }
    }

    // Generates a performance summary
    public static void analyzeStudent(Student student) {
        double average = calculateAverage(student.getMarks());
        String grade = determineGrade(average);
        String trend = detectTrend(student.getMarks());

        System.out.println("\n------ Student Performance Report ------");
        System.out.println("Student Name: " + student.getName());
        System.out.println("Marks: " + student.getMarks());
        System.out.printf("Average: %.2f%%\n", average);
        System.out.println("Grade: " + grade);
        System.out.println("Performance Trend: " + trend);

        if (trend.equals("Improving")) {
            System.out.println("Insight: The student is showing improvement.");
        } else if (trend.equals("Declining")) {
            System.out.println("Insight: The student may need academic support.");
        } else {
            System.out.println("Insight: Monitor performance in future assessments.");
        }

        System.out.println("--------------------------------------");
    }

    // Validates marks before accepting them
    public static boolean validateMark(double mark) {
        return mark >= 0 && mark <= 100;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("STUDENT PERFORMANCE TREND ANALYZER");
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        System.out.print("Enter number of assessments: ");
        int count = scanner.nextInt();

        if (count <= 0) {
            System.out.println("Number of assessments must be positive.");
            scanner.close();
            return;
        }

        List<Double> marks = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            System.out.print("Enter mark for assessment " + (i + 1) + ": ");
            double mark = scanner.nextDouble();

            if (!validateMark(mark)) {
                System.out.println("Invalid mark. Marks must be between 0 and 100.");
                i--;
                continue;
            }

            marks.add(mark);
        }

        Student student = new Student(name, marks);
        analyzeStudent(student);

        scanner.close();
    }
}
