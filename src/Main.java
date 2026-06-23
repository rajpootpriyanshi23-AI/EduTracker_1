import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        ArrayList<Integer> grades = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter grade for Student " + (i + 1) + ": ");
            grades.add(sc.nextInt());
        }

        int highest = Collections.max(grades);
        int lowest = Collections.min(grades);

        double sum = 0;
        for (int grade : grades) {
            sum += grade;
        }

        double average = sum / n;

        System.out.println("\n--- Report ---");
        System.out.println("Average Score: " + average);
        System.out.println("Highest Score: " + highest);
        System.out.println("Lowest Score: " + lowest);

        sc.close();
    }
}

