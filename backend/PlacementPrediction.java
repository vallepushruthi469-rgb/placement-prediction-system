import java.util.Scanner;

public class PlacementPrediction {

    // Method to predict placement
    public static String predictPlacement(double cgpa,
                                          int aptitude,
                                          int communication,
                                          int internships) {

        int score = 0;

        // Conditions
        if (cgpa >= 7.0) {
            score++;
        }

        if (aptitude >= 70) {
            score++;
        }

        if (communication >= 7) {
            score++;
        }

        if (internships >= 1) {
            score++;
        }

        // Final prediction
        if (score >= 3) {
            return "PLACED";
        } else {
            return "NOT PLACED";
        }
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input
        System.out.println("===== Placement Prediction System =====");

        System.out.print("Enter CGPA: ");
        double cgpa = sc.nextDouble();

        System.out.print("Enter Aptitude Score: ");
        int aptitude = sc.nextInt();

        System.out.print("Enter Communication Rating (1-10): ");
        int communication = sc.nextInt();

        System.out.print("Enter Number of Internships: ");
        int internships = sc.nextInt();

        // Prediction
        String result = predictPlacement(
                cgpa,
                aptitude,
                communication,
                internships
        );

        // Output
        System.out.println("\n===== Prediction Result =====");
        System.out.println("Placement Status: " + result);

        // Suggestions
        System.out.println("\n===== Suggestions =====");

        if (cgpa < 7.0) {
            System.out.println("- Improve CGPA");
        }

        if (aptitude < 70) {
            System.out.println("- Practice Aptitude Questions");
        }

        if (communication < 7) {
            System.out.println("- Improve Communication Skills");
        }

        if (internships < 1) {
            System.out.println("- Try to do Internships");
        }

        sc.close();
    }
}