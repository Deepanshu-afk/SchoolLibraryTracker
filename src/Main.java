import java.io.*;
import java.util.*;


public class Main {
    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();
        students.add(new Student(101, "Neha", Arrays.asList("Maths", "Science")));
        students.add(new Student(102, "Anil", Arrays.asList("English")));
        students.add(new Student(103, "Rahul", Arrays.asList()));
        students.add(new Student(104, "Ria", Arrays.asList("Maths")));
        students.add(new Student(105, "Sara", Arrays.asList("History", "Science")));

        System.out.println("Student Name & Borrowed Book Count:");
        for (Student s : students) {
            System.out.println(s.getName() + " has " + s.getBorrowedBooks().size() + " book.");
        }
        // ----- Set & Map Operations -----
        HashSet<String> uniqueBooks = new HashSet<>(Arrays.asList("Maths", "Science", "English", "History"));
        HashMap<Integer, Student> studentMap = new HashMap<>();
        for (Student s : students) {
            studentMap.put(s.getId(), s);
        }

        System.out.println("Students whose names start with 'R':");
        for (Student s : students) {
            if (s.getName().startsWith("R")) {
                System.out.println(s.getName());
            }
        }

        String fileName = "library.txt";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Student s : students) {
                writer.write(s.toString());
                writer.newLine();
            }
            System.out.println(fileName);
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }

        List<Student> loadedStudents = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                List<String> books = parts.length > 2 && !parts[2].isEmpty() ?
                        Arrays.asList(parts[2].split(",")) : new ArrayList<>();
                loadedStudents.add(new Student(id, name, books));
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        String searchBook = "Science";
        System.out.println("\nStudents who borrowed '" + searchBook + "':");
        for (Student s : loadedStudents) {
            if (s.getBorrowedBooks().contains(searchBook)) {
                System.out.println(s.getName());
            }
        }

        Student maxBooksStudent = loadedStudents.stream()
                .max(Comparator.comparingInt(s -> s.getBorrowedBooks().size()))
                .orElse(null);
        if (maxBooksStudent != null) {
            System.out.println("\nStudent with maximum books borrowed: " + maxBooksStudent.getName());
        }

        loadedStudents.removeIf(s -> s.getBorrowedBooks().isEmpty());

        TreeSet<String> sortedNames = new TreeSet<>();
        for (Student s : loadedStudents) {
            sortedNames.add(s.getName());
        }
        System.out.println("\nSorted Student Names:");
        for (String name : sortedNames) {
            System.out.println(name);
        }

        // Merge two lists without duplicates
        List<Student> newStudents = Arrays.asList(
                new Student(106, "Amit", Arrays.asList("Maths")),
                new Student(105, "Sara", Arrays.asList("Science")) // duplicate ID
        );
        Map<Integer, Student> mergedMap = new HashMap<>();
        for (Student s : loadedStudents) mergedMap.put(s.getId(), s);
        for (Student s : newStudents) mergedMap.putIfAbsent(s.getId(), s);

        List<Student> mergedList = new ArrayList<>(mergedMap.values());

        int updateId = 102;
        String newBook = "Physics";
        if (mergedMap.containsKey(updateId)) {
            mergedMap.get(updateId).addBook(newBook);

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
                for (Student s : mergedList) {
                    writer.write(s.toString());
                    writer.newLine();
                }
            } catch (IOException e) {
                System.out.println("Error writing file: " + e.getMessage());
            }

            System.out.println("\nFinal Student Records:");
            for (Student s : mergedList) {
                System.out.println(s);
            }
        }
    }
}