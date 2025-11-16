import java.util.*;

public class SimpleLoginSystem {

    static Scanner sc = new Scanner(System.in);

    // Stored user (hardcoded)
    static String username = "student";
    static String password = "1234";
    static String fullName = "Default Student";
    static String email = "student@example.com";

    public static void main(String[] args) {

        System.out.println("=====================================");
        System.out.println("      WELCOME TO EXAM PORTAL");
        System.out.println("=====================================\n");

        while (true) {
            if (login()) {
                homeMenu();
            } else {
                System.out.println("\n❌ Invalid Login. Try again.\n");
            }
        }
    }

    // -------------------- LOGIN --------------------
    static boolean login() {
        System.out.println("========== LOGIN ==========");
        System.out.print("Username: ");
        String u = sc.nextLine().trim().toLowerCase();
        System.out.print("Password: ");
        String p = sc.nextLine().trim();

        return u.equals(username.toLowerCase()) && p.equals(password);
    }

    // -------------------- HOME MENU --------------------
    static void homeMenu() {
        while (true) {
            System.out.println("\n========== HOME MENU ==========");
            System.out.println("1. Start Quiz");
            System.out.println("2. Update Profile");
            System.out.println("3. View Profile");
            System.out.println("4. Logout");
            System.out.print("Enter choice: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1": startQuiz(); break;
                case "2": updateProfile(); break;
                case "3": viewProfile(); break;
                case "4":
                    System.out.println("\n✔ Logged out successfully.\n");
                    return;
                default:
                    System.out.println("❌ Invalid choice. Try again.");
            }
        }
    }

    // -------------------- PROFILE UPDATE --------------------
    static void updateProfile() {
        System.out.println("\n========== UPDATE PROFILE ==========");

        System.out.print("New Full Name: ");
        fullName = sc.nextLine();

        System.out.print("New Email: ");
        email = sc.nextLine();

        System.out.print("Do you want to change password? (y/n): ");
        if (sc.nextLine().trim().equalsIgnoreCase("y")) {
            System.out.print("Enter old password: ");
            String oldp = sc.nextLine();

            if (oldp.equals(password)) {
                System.out.print("Enter new password: ");
                password = sc.nextLine();
                System.out.println("✔ Password updated.");
            } else {
                System.out.println("❌ Incorrect old password.");
            }
        }

        System.out.println("✔ Profile updated successfully!");
    }

    // -------------------- VIEW PROFILE --------------------
    static void viewProfile() {
        System.out.println("\n========== PROFILE DETAILS ==========");
        System.out.println("Full Name : " + fullName);
        System.out.println("Email     : " + email);
        System.out.println("Username  : " + username);
    }

    // -------------------- QUIZ START --------------------
    static void startQuiz() {
        System.out.println("\n========== QUIZ STARTED ==========");
        System.out.println("⏳ Timer: 30 seconds\n");

        String[] questions = {
            "1. Capital of India?\nA) Mumbai  B) Delhi  C) Kolkata  D) Chennai",
            "2. 2 + 5 = ?\nA) 5  B) 6  C) 7  D) 10",
            "3. Java is a?\nA) Language  B) OS  C) Browser  D) Hardware",
            "4. OOP stands for?\nA) Other Object Program  B) Object Oriented Programming  C) Only Oriented Program  D) None",
            "5. JVM stands for?\nA) Java Virtual Machine  B) Just Vector Machine  C) Java Vendor Model  D) None"
        };

        char[] correct = {'B', 'C', 'A', 'B', 'A'};
        char[] answers = new char[5];

        int timeLimit = 30; // seconds
        long start = System.currentTimeMillis();

        for (int i = 0; i < 5; i++) {

            long elapsed = (System.currentTimeMillis() - start) / 1000;
            if (elapsed >= timeLimit) {
                System.out.println("\n⏳ Time Up! Auto-submitting...");
                break;
            }

            int remaining = timeLimit - (int) elapsed;
            System.out.println("\nTime Left: " + remaining + " sec");
            System.out.println(questions[i]);
            System.out.print("Answer (A/B/C/D): ");

            String ans = sc.nextLine().trim().toUpperCase();

            // Validate input
            if (ans.length() != 1 || "ABCD".indexOf(ans.charAt(0)) == -1) {
                System.out.println("❌ Invalid option. Marked as unanswered.");
                answers[i] = '-';
            } else {
                answers[i] = ans.charAt(0);
            }
        }

        gradeQuiz(answers, correct);
    }

    // -------------------- RESULT --------------------
    static void gradeQuiz(char[] ans, char[] correct) {
        int score = 0;

        for (int i = 0; i < correct.length; i++) {
            if (ans[i] == correct[i]) score++;
        }

        System.out.println("\n========== RESULT ==========");
        System.out.println("Marks: " + score + "/" + correct.length);

        double percentage = (score / 5.0) * 100;
        System.out.println("Percentage: " + percentage + "%");

        if (percentage >= 80) System.out.println("Grade: A");
        else if (percentage >= 60) System.out.println("Grade: B");
        else if (percentage >= 40) System.out.println("Grade: C");
        else System.out.println("Grade: D");
    }
}
