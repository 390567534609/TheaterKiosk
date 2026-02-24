import java.util.Scanner;
public static void main(String[] args) {
    try (Scanner scanner = new Scanner(System.in)) {
        System.out.println("Enter your age: ");
        int age = scanner.nextInt();
        if (age >= 21) {
            System.out.println("You qualify for a paper wrist band!");
        }
    }
}