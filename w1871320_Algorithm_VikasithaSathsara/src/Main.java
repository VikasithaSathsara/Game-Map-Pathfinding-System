
/*
Name : Vikasitha Sathsara
UOW Number : w1871320
IIT Number : 20212024
*/


import java.io.File;
import java.io.IOException;
import java.util.Objects;
import java.util.Scanner;

public class Main {
    private static int counter;

    // Main method to run the program
    public static void main(String[] args) throws IOException {

        boolean isLooping = true;
        String fileName = null;
        String filePath = null;

        while (isLooping) {
            Scanner scanner = new Scanner(System.in);
            System.out.println("\n----Select the input type----");
            System.out.println(" 1. Maze ");
            System.out.println(" 2. Check benchmark ");
            System.out.print("Your Option : ");

            try {
                int input = Integer.parseInt(scanner.nextLine());
                if (input == 1) {
                    System.out.println("Files in Example");
                    displayFilesInFolder("src/Examples/maze/");
                    System.out.println("Enter the Maze Number : ");

                    try {
                        int fileNumber = Integer.parseInt(scanner.nextLine());
                        fileName = getFileByNumber("src/Examples/maze/", fileNumber);
                        if (fileName == null) {
                            System.out.println("Invalid Maze Number. Please try again.");
                            continue;
                        }
                        filePath = "src/Examples/maze/" + fileName;

                    } catch (NumberFormatException e) {
                        System.out.println("Please Enter an Integer...\n");
                        continue;
                    }

                } else if (input == 2) {
                    System.out.println("Files in Benchmark");
                    displayFilesInFolder("src/Examples/benchmark/");
                    System.out.println("Enter the Benchmark file Number : ");

                    try {
                        int fileNumber = Integer.parseInt(scanner.nextLine());
                        fileName = getFileByNumber("src/Examples/benchmark/", fileNumber);
                        if (fileName == null) {
                            System.out.println("Invalid Maze Number. Please try again.");
                            continue;
                        }
                        filePath = "src/Examples/benchmark/" + fileName;

                    } catch (NumberFormatException e) {
                        System.out.println("Please Enter an Integer...\n");
                        continue;

                    }

                } else {
                    System.out.println("Invalid Input !!!");
                    continue;
                }

                System.out.println("Selected file : " + fileName);
                ShortestPath mazeSolver = new ShortestPath();
                mazeSolver.printPath(filePath);

                Scanner menuScanner = new Scanner(System.in);
                System.out.println("Press any key to Go to Menu : ");
                String menu = menuScanner.nextLine().toLowerCase();
                if (Objects.equals(menu, "")) {
                    isLooping = true;
                }

            } catch (NumberFormatException e) {
                System.out.println("Please Enter an Integer...\n");

            }
        }
    }

    // Get file by its number from a given folder
    public static String getFileByNumber(String folderPath, int mazeNumber) {
        File folder = new File(folderPath);
        File[] files = folder.listFiles();
        counter = 1;

        for (File file : files) {
            if (file.isFile()) {
                if (counter == mazeNumber) {
                    return file.getName();
                }
                counter++;
            }
        }
        return null;
    }

    // Display files in a given folder
    public static void displayFilesInFolder(String folderPath) {
        File folder = new File(folderPath);
        File[] files = folder.listFiles();
        counter = 1;

        for (File file : files) {
            if (file.isFile()) {
                System.out.println(counter + ". " + file.getName());
                counter++;
            }
        }
    }
}