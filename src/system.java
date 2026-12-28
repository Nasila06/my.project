//package studentmng;

import java.io.*;
import java.util.Scanner;

public class system {
    static Scanner sc = new Scanner(System.in);
    static final File DATA = new File("students.txt");
    static final File TEMP = new File("temp.txt");

    public static void main(String[] args) {
        while (true) {
            clearScreen();
            System.out.println("===== STUDENT MANAGEMENT =====");
            System.out.println("1. Add\n2. View all\n3. Search\n4. Update\n5. Delete\n0. Exit");

            switch (ask("Choose")) {
                case "1" -> add();
                case "2" -> view();
                case "3" -> search();
                case "4" -> update();
                case "5" -> del();
                case "0" -> { return; }
                default -> System.out.println("Invalid choice.");
            }
            pause();
        }
    }

    // ---------- input helpers ----------
    static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    static String ask(String label) {
        while (true) {
            System.out.print(label + ": ");
            String value = sc.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("  This field cannot be empty.");
        }
    }

    static int askAge() {
        while (true) {
            try {
                int age = Integer.parseInt(ask("Age"));
                if (age > 0 && age <= 120) return age;
            } catch (NumberFormatException e) {
                // not a number, so ask again
            }
            System.out.println("  Enter a number from 1 to 120.");
        }
    }

    static void askDetails(Student s) {
        s.name = ask("Full name");
        s.age = askAge();
        s.course = ask("Course");
        s.phone = ask("Phone");
    }

    static void pause() {
        System.out.print("\nPress Enter to continue...");
        sc.nextLine();
    }

    // ---------- file helpers ----------
    // Returns the next student, or null at the end of the file
    static Student read(BufferedReader f) throws IOException {
        String name = f.readLine();
        if (name == null) return null;
        Student s = new Student();
        s.name = name;
        s.age = Integer.parseInt(f.readLine());
        s.regNo = f.readLine();
        s.course = f.readLine();
        s.phone = f.readLine();
        return s;
    }

    static void write(PrintWriter f, Student s) {
        f.println(s.name);
        f.println(s.age);
        f.println(s.regNo);
        f.println(s.course);
        f.println(s.phone);
    }

    static Student find(String reg) {
        try (BufferedReader f = new BufferedReader(new FileReader(DATA))) {
            Student s;
            while ((s = read(f)) != null) {
                if (s.regNo.equalsIgnoreCase(reg)) return s;
            }
        } catch (FileNotFoundException e) {
            // no file yet, so no students
        } catch (IOException e) {
            System.out.println("[ERROR] File reading error!");
        }
        return null;
    }

    // Rewrites the file, replacing one student (or removing it if replacement is null)
    static boolean rewrite(String reg, Student replacement) {
        try (BufferedReader f = new BufferedReader(new FileReader(DATA));
             PrintWriter t = new PrintWriter(new FileWriter(TEMP))) {
            Student s;
            while ((s = read(f)) != null) {
                if (!s.regNo.equalsIgnoreCase(reg)) write(t, s);
                else if (replacement != null) write(t, replacement);
            }
            if (t.checkError()) return false;
        } catch (IOException e) {
            return false;
        }
        return TEMP.renameTo(DATA); // replaces the old file on Linux
    }

    // ---------- menu actions ----------
    static void add() {
        System.out.println("\n========== ADD STUDENT ==========\n");
        String reg = ask("Registration No");
        if (find(reg) != null) {
            System.out.println("[ERROR] Registration exists!");
            return;
        }
        Student s = new Student();
        s.regNo = reg;
        askDetails(s);
        try (PrintWriter f = new PrintWriter(new FileWriter(DATA, true))) {
            write(f, s);
            System.out.println(f.checkError() ? "[ERROR] Could not save!" : "[SUCCESS] Student added!");
        } catch (IOException e) {
            System.out.println("[ERROR] Could not save to file!");
        }
    }

    static void view() {
        System.out.println("\n========== ALL STUDENTS ==========\n");
        try (BufferedReader f = new BufferedReader(new FileReader(DATA))) {
            int count = 0;
            Student s;
            while ((s = read(f)) != null) {
                s.display(++count);
            }
            System.out.println("\nTotal: " + count + " students");
        } catch (FileNotFoundException e) {
            System.out.println("No students found.");
        } catch (IOException e) {
            System.out.println("[ERROR] File reading error!");
        }
    }

    static void search() {
        System.out.println("\n========== SEARCH STUDENT ==========\n");
        Student s = find(ask("Registration No"));
        if (s == null) {
            System.out.println("[ERROR] Not found!");
            return;
        }
        System.out.println("Name: " + s.name);
        System.out.println("Age: " + s.age);
        System.out.println("Reg No: " + s.regNo);
        System.out.println("Course: " + s.course);
        System.out.println("Phone: " + s.phone);
    }

    static void update() {
        System.out.println("\n========== UPDATE STUDENT ==========\n");
        Student s = find(ask("Registration No"));
        if (s == null) {
            System.out.println("[ERROR] Not found!");
            return;
        }
        askDetails(s);
        System.out.println(rewrite(s.regNo, s) ? "[SUCCESS] Updated!" : "[ERROR] Update failed!");
    }

    static void del() {
        System.out.println("\n========== DELETE STUDENT ==========\n");
        Student s = find(ask("Registration No"));
        if (s == null) {
            System.out.println("[ERROR] Not found!");
        } else if (!ask("Delete " + s.name + "? (y/n)").equalsIgnoreCase("y")) {
            System.out.println("Cancelled.");
        } else {
            System.out.println(rewrite(s.regNo, null) ? "[SUCCESS] Deleted!" : "[ERROR] Delete failed!");
        }
    }
}