import java.util.ArrayList;
import java.util.Scanner;
import java.io.IOException;

public class Main {

    private static Scanner scan = new Scanner(System.in);
    private static ArrayList<String> list = new ArrayList<>();

    private static boolean needsToBeSaved = false;
    private static boolean fileLoaded = false;
    private static String currentFileName = "";

    public static void main(String[] args) {

        String choice = "";

        while (!choice.equals("Q")) {

            System.out.println("\nA - Add");
            System.out.println("D - Delete");
            System.out.println("P - Print");
            System.out.println("O - Open");
            System.out.println("S - Save");
            System.out.println("C - Clear");
            System.out.println("Q - Quit");
            System.out.print("Choice: ");

            choice = scan.nextLine().toUpperCase();

            if (choice.equals("A")) {
                System.out.print("Enter item to add: ");
                String item = scan.nextLine();
                if (!item.isEmpty()) {
                    list.add(item);
                    needsToBeSaved = true;
                }
            }

            else if (choice.equals("D")) {
                if (list.size() == 0) {
                    System.out.println("List is empty.");
                } else {
                    printList();
                    System.out.print("Enter number to delete: ");
                    if (scan.hasNextInt()) {
                        int num = scan.nextInt();
                        scan.nextLine();
                        if (num >= 1 && num <= list.size()) {
                            list.remove(num - 1);
                            needsToBeSaved = true;
                        }
                    } else {
                        scan.nextLine();
                    }
                }
            }

            else if (choice.equals("P")) {
                printList();
            }

            else if (choice.equals("C")) {
                list.clear();
                needsToBeSaved = true;
                fileLoaded = false;
                currentFileName = "";
                System.out.println("List cleared.");
            }

            else if (choice.equals("O")) {
                if (needsToBeSaved) {
                    System.out.print("Unsaved changes. Save first? (Y/N): ");
                    String ans = scan.nextLine().toUpperCase();
                    if (ans.equals("Y")) {
                        saveFile();
                    }
                }

                list.clear();
                try {
                    currentFileName = IOHelper.openFile(list);
                    fileLoaded = true;
                    needsToBeSaved = false;
                } catch (IOException e) {
                    System.out.println("Error opening file.");
                }
            }

            else if (choice.equals("S")) {
                saveFile();
            }
        }

        if (needsToBeSaved) {
            System.out.print("Save before quitting? (Y/N): ");
            String ans = scan.nextLine().toUpperCase();
            if (ans.equals("Y")) {
                saveFile();
            }
        }

        System.out.println("Goodbye.");
    }

    private static void printList() {
        if (list.size() == 0) {
            System.out.println("List is empty.");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.println((i + 1) + ". " + list.get(i));
            }
        }
    }

    private static void saveFile() {
        try {
            if (fileLoaded) {
                IOHelper.writeFile(list, currentFileName);
            } else {
                System.out.print("Enter file name: ");
                String name = scan.nextLine();
                if (!name.endsWith(".txt")) {
                    name += ".txt";
                }
                IOHelper.writeFile(list, name);
                currentFileName = name;
                fileLoaded = true;
            }
            needsToBeSaved = false;
        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }
}
