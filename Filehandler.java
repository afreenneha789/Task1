import java.io.*;
import java.util.Scanner;

public class FileHandler {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        String filePath = "sample.txt"; // You can change this path

        while (true) {
            System.out.println("\n==== FILE HANDLING UTILITY ====");
            System.out.println("1. Write to File");
            System.out.println("2. Read File");
            System.out.println("3. Append to File");
            System.out.println("4. Modify File Content");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> writeToFile(filePath);
                case 2 -> readFile(filePath);
                case 3 -> appendToFile(filePath);
                case 4 -> modifyFileContent(filePath);
                case 5 -> {
                    System.out.println("Exiting program.");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void writeToFile(String filePath) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            System.out.print("Enter content to write: ");
            String content = scanner.nextLine();
            writer.write(content);
            System.out.println("File written successfully.");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    private static void readFile(String filePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            System.out.println("\nFile Contents:");
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    private static void appendToFile(String filePath) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
            System.out.print("Enter content to append: ");
            String content = scanner.nextLine();
            writer.newLine(); // to start from a new line
            writer.write(content);
            System.out.println("Content appended successfully.");
        } catch (IOException e) {
            System.out.println("Error appending to file: " + e.getMessage());
        }
    }

    private static void modifyFileContent(String filePath) {
        System.out.print("Enter the word/phrase to replace: ");
        String target = scanner.nextLine();
        System.out.print("Enter the replacement word/phrase: ");
        String replacement = scanner.nextLine();

        File file = new File(filePath);
        StringBuilder content = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line.replace(target, replacement)).append("\n");
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write(content.toString());
            System.out.println("File modified successfully.");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}
