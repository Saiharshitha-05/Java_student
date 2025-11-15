import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagement {
    static class Student {
        private int roll;
        private String name;
        private int age;

        public Student(int roll, String name, int age) {
            this.roll = roll;
            this.name = name;
            this.age = age;
        }

        public int getRoll() { return roll; }
        public String getName() { return name; }
        public int getAge() { return age; }

        public void setName(String name) { this.name = name; }
        public void setAge(int age) { this.age = age; }

        @Override
        public String toString() {
            return "Roll: " + roll + ", Name: " + name + ", Age: " + age;
        }
    }

    private ArrayList<Student> students = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        StudentManagement app = new StudentManagement();
        app.run();
    }

    private void run() {
        int choice;
        do {
            showMenu();
            choice = readInt("Enter choice: ");
            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewAll();
                case 3 -> searchStudent();
                case 4 -> updateStudent();
                case 5 -> deleteStudent();
                case 0 -> System.out.println("Exiting Student Management.");
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);
    }

    private void showMenu() {
        System.out.println("\n--- Student Management Menu ---");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by Roll");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("0. Exit");
    }

    private void addStudent() {
        int roll = readInt("Enter roll number: ");
        if (findByRoll(roll) != null) {
            System.out.println("Roll number already exists.");
            return;
        }
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        int age = readInt("Enter age: ");
        students.add(new Student(roll, name, age));
        System.out.println("Student added.");
    }

    private void viewAll() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }
        System.out.println("\nList of Students:");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    private void searchStudent() {
        int roll = readInt("Enter roll number to search: ");
        Student s = findByRoll(roll);
        if (s == null) System.out.println("Student not found.");
        else System.out.println(s);
    }

    private void updateStudent() {
        int roll = readInt("Enter roll number to update: ");
        Student s = findByRoll(roll);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.print("Enter new name (leave blank to keep): ");
        String name = sc.nextLine();
        if (!name.isBlank()) s.setName(name);
        String ageStr;
        System.out.print("Enter new age (leave blank to keep): ");
        ageStr = sc.nextLine();
        if (!ageStr.isBlank()) {
            try {
                s.setAge(Integer.parseInt(ageStr));
            } catch (NumberFormatException e) {
                System.out.println("Invalid age input. Keeping old age.");
            }
        }
        System.out.println("Student updated.");
    }

    private void deleteStudent() {
        int roll = readInt("Enter roll number to delete: ");
        Student s = findByRoll(roll);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        students.remove(s);
        System.out.println("Student removed.");
    }

    private Student findByRoll(int roll) {
        for (Student s : students) if (s.getRoll() == roll) return s;
        return null;
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine();
            try {
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}

// ---------------------------
// FILE: LibraryManagement.java
// ---------------------------
import java.util.ArrayList;
import java.util.Scanner;

public class LibraryManagement {
    static class Book {
        private int id;
        private String title;
        private String author;
        private boolean issued;

        public Book(int id, String title, String author) {
            this.id = id;
            this.title = title;
            this.author = author;
            this.issued = false;
        }

        public int getId() { return id; }
        public String getTitle() { return title; }
        public String getAuthor() { return author; }
        public boolean isIssued() { return issued; }
        public void setIssued(boolean issued) { this.issued = issued; }

        @Override
        public String toString() {
            return "ID: " + id + ", Title: " + title + ", Author: " + author + ", Issued: " + issued;
        }
    }

    private ArrayList<Book> books = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        LibraryManagement app = new LibraryManagement();
        app.run();
    }

    private void run() {
        int choice;
        do {
            showMenu();
            choice = readInt("Enter choice: ");
            switch (choice) {
                case 1 -> addBook();
                case 2 -> viewBooks();
                case 3 -> issueBook();
                case 4 -> returnBook();
                case 5 -> searchBook();
                case 0 -> System.out.println("Exiting Library Management.");
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);
    }

    private void showMenu() {
        System.out.println("\n--- Library Management Menu ---");
        System.out.println("1. Add Book");
        System.out.println("2. View All Books");
        System.out.println("3. Issue Book");
        System.out.println("4. Return Book");
        System.out.println("5. Search Book by ID");
        System.out.println("0. Exit");
    }

    private void addBook() {
        int id = readInt("Enter book ID: ");
        if (findById(id) != null) {
            System.out.println("Book ID already exists.");
            return;
        }
        System.out.print("Enter title: ");
        String title = sc.nextLine();
        System.out.print("Enter author: ");
        String author = sc.nextLine();
        books.add(new Book(id, title, author));
        System.out.println("Book added.");
    }

    private void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        System.out.println("\nList of Books:");
        for (Book b : books) {
            System.out.println(b);
        }
    }

    private void issueBook() {
        int id = readInt("Enter book ID to issue: ");
        Book b = findById(id);
        if (b == null) { System.out.println("Book not found."); return; }
        if (b.isIssued()) { System.out.println("Book already issued."); return; }
        b.setIssued(true);
        System.out.println("Book issued.");
    }

    private void returnBook() {
        int id = readInt("Enter book ID to return: ");
        Book b = findById(id);
        if (b == null) { System.out.println("Book not found."); return; }
        if (!b.isIssued()) { System.out.println("Book is not issued."); return; }
        b.setIssued(false);
        System.out.println("Book returned.");
    }

    private void searchBook() {
        int id = readInt("Enter book ID to search: ");
        Book b = findById(id);
        if (b == null) System.out.println("Book not found.");
        else System.out.println(b);
    }

    private Book findById(int id) {
        for (Book b : books) if (b.getId() == id) return b;
        return null;
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine();
            try {
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}

// ---------------------------
// FILE: .gitignore
// ---------------------------
/target/
*.class

// End of document
