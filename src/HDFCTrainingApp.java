import java.util.Scanner;

public class HDFCTrainingApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Employee emp = new Employee();
        emp.readDetails(sc);

        emp.trainingModule = new TrainingModule("Java Basics", 10);

        emp.showDetails();
        emp.trainingModule.showModule();

        int base = 5000;
        System.out.println("\nBonus (base " + base + "): " + emp.calculateBonus(base));
        System.out.println("Bonus (base " + base + ", rating 5): " + emp.calculateBonus(base, 5));

        StringAnalyzer sa = new StringAnalyzer();

        System.out.print("\nEnter a sentence to reverse: ");
        String sentence = sc.nextLine();
        String reversed = sa.reverseSentence(sentence);
        System.out.println("Original: " + sentence);
        System.out.println("Reversed: " + reversed);

        sa.demonstrateMutability();
        sa.sampleStringMethods();

        System.out.print("\nEnter number of training scores: ");
        int n = sc.nextInt();
        int[] scores = new int[n];
        System.out.println("Enter " + n + " scores:");
        for (int i = 0; i < n; i++) {
            scores[i] = sc.nextInt();
        }
        sc.nextLine();

        int max = scores[0], min = scores[0];
        double sum = 0;
        System.out.print("Scores: ");
        for (int score : scores) {
            System.out.print(score + " ");
            if (score > max) max = score;
            if (score < min) min = score;
            sum += score;
        }
        System.out.printf("\nAverage: %.1f | Max: %d | Min: %d\n", sum / n, max, min);

        // 2D Array: Multiplication table 3x3
        System.out.println("\nMultiplication Table:");
        int[][] table = new int[3][3];
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                table[i-1][j-1] = i * j;
                System.out.print(table[i-1][j-1] + " ");
            }
            System.out.println();
        }

        // Command-line arguments: sum 3 integers
        if (args.length == 3) {
            try {
                int a = Integer.parseInt(args[0]);
                int b = Integer.parseInt(args[1]);
                int c = Integer.parseInt(args[2]);
                System.out.println("\nSum from args: " + (a + b + c));
            } catch (NumberFormatException e) {
                System.out.println("\nInvalid command-line arguments. Provide 3 integers.");
            }
        } else {
            System.out.println("\nProvide exactly 3 integers as command-line arguments for sum.");
        }

        sc.close();
    }
}
