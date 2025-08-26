import java.util.*;

class Student {
    String name;
    ArrayList<Integer> scores;

    Student(String name, ArrayList<Integer> scores) {
        this.name = name;
        this.scores = scores;
    }

    double getAverage() {
        int sum = 0;
        for (int s : scores) sum += s;
        return (double) sum / scores.size();
    }

    int getHighest() {
        return Collections.max(scores);
    }

    int getLowest() {
        return Collections.min(scores);
    }
}

public class StudentGradeTracker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter student name: ");
            String name = scanner.nextLine();
            ArrayList<Integer> scores = new ArrayList<>();
            System.out.print("Enter 3 scores separated by spaces: ");
            for (int j = 0; j < 3; j++) {
                scores.add(scanner.nextInt());
            }
            scanner.nextLine(); // Consume newline
            students.add(new Student(name, scores));
        }

        System.out.println("\n--- Student Report ---");
        for (Student s : students) {
            System.out.println("Name: " + s.name);
            System.out.println("Average: " + s.getAverage());
            System.out.println("Highest: " + s.getHighest());
            System.out.println("Lowest: " + s.getLowest());
            System.out.println();
        }
        scanner.close();
    }
}