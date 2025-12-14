import javax.swing.JFileChooser;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner scan = new Scanner(System.in);
    static ArrayList<String> list = new ArrayList<>();

    static boolean needsToBeSaved = false;
    static File currentFile = null;

    public static void main(String[] args) {

        boolean quit = false;

        while (!quit) {
            System.out.println("\nA - Add");
            System.out.println("D - Delete");
            System.out.println("P - Print");
            System.out.println("O - Open");
            System.out.println("S - Save");
            System.out.println("C - Clear");
            System.out.println("Q - Quit");

            System.out.print("Choice: ");
            String choice = scan.nextLine().toUpperCase();

            if (choice.equals("A")) addItem();
            else if (choice.equals("D")) deleteItem();
            else if (choice.equals("P")) printList();
            else if (choice.equals("O")) openFile();
            else if (choice.equals("S")) saveFile();
            else if (choice.equals("C")) clearList();
            else if (choice.equals("Q")) quit = quitProgram();
            else System.out.println("Invalid choice.");
        }
    }

    static void addItem() {
        System.out.print("Enter item: ");
        String item = scan.nextLine();
        if (!item.isEmpty()) {
            list.add(item);
            needsToBeSaved = true;
        }
    }

    static void deleteItem() {
        if (list.isEmpty()) {
            System.out.println("List is empty.");
            return;
        }

        printList();
        System.out.print("Enter number to delete: ");

        try {
            int num = Integer.parseInt(scan.nextLine());
            if (num >= 1 && num <= list.size()) {
                list.remove(num - 1);
                needsToBeSaved = true;
            } else {
                System.out.println("Invalid number.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a number.");
        }
    }

    static void printList() {
        if (list.isEmpty()) {
            System.out.println("List is empty.");
            return;
        }

        for (int i = 0; i < list.size(); i++) {
            System.out.println((i + 1) + ". " + list.get(i));
        }
    }

    static void clearList() {
        if (!list.isEmpty()) {
            list.clear();
            needsToBeSaved = true;
        }
    }

    static void openFile() {

        if (needsToBeSaved) {
            System.out.print("Save current list first? (Y/N): ");
            String ans = scan.nextLine().toUpperCase();
            if (ans.equals("Y")) saveFile();
        }

        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION) {
            currentFile = chooser.getSelectedFile();
            list.clear();

            try {
                BufferedReader reader = new BufferedReader(new FileReader(currentFile));
                String line;
                while ((line = reader.readLine()) != null) {
                    list.add(line);
                }
                reader.close();
                needsToBeSaved = false;
            } catch (IOException e) {
                System.out.println("Error opening file.");
            }
        }
    }

    static void saveFile() {

        if (currentFile == null) {
            JFileChooser chooser = new JFileChooser();
            int result = chooser.showSaveDialog(null);
            if (result == JFileChooser.APPROVE_OPTION) {
                currentFile = chooser.getSelectedFile();
            } else {
                return;
            }
        }

        if (!currentFile.getName().endsWith(".txt")) {
            currentFile = new File(currentFile.getAbsolutePath() + ".txt");
        }

        try {
            PrintWriter writer = new PrintWriter(new FileWriter(currentFile));
            for (String item : list) {
                writer.println(item);
            }
            writer.close();
            needsToBeSaved = false;
        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }

    static boolean quitProgram() {
        if (needsToBeSaved) {
            System.out.print("Save before quitting? (Y/N): ");
            String ans = scan.nextLine().toUpperCase();
            if (ans.equals("Y")) saveFile();
        }
        return true;
    }
}


