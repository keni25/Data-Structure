// Module 1: Student Records Storage

import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.Scanner;


class Student {
    String matricID;
    String name;
    String street;
    String city;
    String state;
    String district;
    String postcode;
    String programme;
    double cgpa;
    String userID;

    public Student(String matricID, String name, String street, String city, String state, String district, String postcode, String programme, double cgpa) {
        this.matricID = matricID;
        this.name = name;
        this.street = street;
        this.city = city;
        this.state = state;
        this.district = district;
        this.postcode = postcode;
        this.programme = programme;
        this.cgpa = cgpa;
        this.userID = UUID.randomUUID().toString(); // Auto-generated unique userID
    }

    public Student(String line) {
        String[] parts = line.split(",", -1); // -1 keeps empty fields too
        this.name = parts[0];
        this.matricID = parts[1];
        this.street = parts[2] + " " + parts[3]; // Street 1 + Street 2
        this.city = parts[4];
        this.district = parts[5];
        this.state = parts[6];
        this.postcode = parts[7];
        this.programme = parts[8];
        this.cgpa = Double.parseDouble(parts[9]);
        this.userID = UUID.randomUUID().toString(); // Generate userID
    }


    @Override
    public String toString() {
        return "Matric ID: " + matricID + ", Name: " + name + ", Programme: " + programme + ", CGPA: " + cgpa;
    }
}

class BSTNode {
    Student student;
    BSTNode left, right;
    int subtreeSize; // Stores the size of the subtree rooted at this node

    public BSTNode(Student student) {
        this.student = student;
        this.left = null;
        this.right = null;
        this.subtreeSize = 1; // Initially, the subtree size is 1 (this node only)
    }
}

class StudentBST {
    public BSTNode root;

    // Insert a new student into the BST
    public void insert(Student student) {
        root = insertRecursive(root, student);
    }

    // Getter for the root node
    public BSTNode getRoot() {
        return root;
    }

    // In-order traversal to populate a list of students
    public void inOrderTraversalToList(BSTNode node, List<Student> students) {
        if (node != null) {
            inOrderTraversalToList(node.left, students);
            students.add(node.student);
            inOrderTraversalToList(node.right, students);
        }
    }

    private BSTNode insertRecursive(BSTNode node, Student student) {
        if (node == null) {
            return new BSTNode(student);
        }
        if (student.matricID.compareTo(node.student.matricID) < 0) {
            node.left = insertRecursive(node.left, student);
        } else if (student.matricID.compareTo(node.student.matricID) > 0) {
            node.right = insertRecursive(node.right, student);
        }
        node.subtreeSize = 1 + getSubtreeSize(node.left) + getSubtreeSize(node.right);
        return node;
    }

    // Delete a student by Matric ID
    public void delete(String matricID) {
        root = deleteRecursive(root, matricID);
    }

    private BSTNode deleteRecursive(BSTNode node, String matricID) {
        if (node == null) {
            return null;
        }
        if (matricID.compareTo(node.student.matricID) < 0) {
            node.left = deleteRecursive(node.left, matricID);
        } else if (matricID.compareTo(node.student.matricID) > 0) {
            node.right = deleteRecursive(node.right, matricID);
        } else {
            // Node to be deleted found
            if (node.left == null) {
                return node.right;
            } else if (node.right == null) {
                return node.left;
            }
            // Replace with the smallest value in the right subtree
            BSTNode smallestNode = findMin(node.right);
            node.student = smallestNode.student;
            node.right = deleteRecursive(node.right, smallestNode.student.matricID);
        }
        node.subtreeSize = 1 + getSubtreeSize(node.left) + getSubtreeSize(node.right);
        return node;
    }

    private BSTNode findMin(BSTNode node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    // Search for a student by Matric ID
    public Student search(String matricID) {
        return searchRecursive(root, matricID);
    }

    private Student searchRecursive(BSTNode node, String matricID) {
        if (node == null) {
            return null;
        }
        if (matricID.compareTo(node.student.matricID) < 0) {
            return searchRecursive(node.left, matricID);
        } else if (matricID.compareTo(node.student.matricID) > 0) {
            return searchRecursive(node.right, matricID);
        } else {
            return node.student;
        }
    }

    // In-order traversal to display all students
    public void inOrderTraversal() {
        inOrderRecursive(root);
    }

    private void inOrderRecursive(BSTNode node) {
        if (node != null) {
            inOrderRecursive(node.left);
            System.out.println(node.student);
            inOrderRecursive(node.right);
        }
    }

    // Get the size of a subtree
    private int getSubtreeSize(BSTNode node) {
        return node == null ? 0 : node.subtreeSize;
    }

    // Get the size of a subtree
    public int size() {
        return root == null ? 0 : root.subtreeSize;
    }
}

// Module 2: Search Engine
class StudentSearchEngine {

    // Search by Matric ID
    public Student searchByMatricID(StudentBST bst, String matricID) {
        return bst.search(matricID);
    }

    // Search by exact name
    public List<Student> searchByName(StudentBST bst, String name) {
        List<Student> results = new ArrayList<>();
        searchByNameRecursive(bst.getRoot(), name, results);
        return results;
    }

    private void searchByNameRecursive(BSTNode node, String name, List<Student> results) {
        if (node != null) {
            if (node.student.name.equalsIgnoreCase(name)) {
                results.add(node.student);
            }
            searchByNameRecursive(node.left, name, results);
            searchByNameRecursive(node.right, name, results);
        }
    }

    // Partial name matching (prefix search)
    public List<Student> searchByPartialName(StudentBST bst, String prefix) {
        List<Student> results = new ArrayList<>();
        searchByPartialNameRecursive(bst.getRoot(), prefix, results);
        return results;
    }

    private void searchByPartialNameRecursive(BSTNode node, String prefix, List<Student> results) {
        if (node != null) {
            if (node.student.name.toLowerCase().startsWith(prefix.toLowerCase())) {
                results.add(node.student);
            }
            searchByPartialNameRecursive(node.left, prefix, results);
            searchByPartialNameRecursive(node.right, prefix, results);
        }
    }

    // Categorical matching (e.g., by state or programme)
    public List<Student> searchByCategory(StudentBST bst, String category, String value) {
        List<Student> results = new ArrayList<>();
        searchByCategoryRecursive(bst.getRoot(), category, value, results);
        return results;
    }

    private void searchByCategoryRecursive(BSTNode node, String category, String value, List<Student> results) {
        if (node != null) {
            switch (category.toLowerCase()) {
                case "state":
                    if (node.student.state.equalsIgnoreCase(value)) {
                        results.add(node.student);
                    }
                    break;
                case "programme":
                    if (node.student.programme.equalsIgnoreCase(value)) {
                        results.add(node.student);
                    }
                    break;
            }
            searchByCategoryRecursive(node.left, category, value, results);
            searchByCategoryRecursive(node.right, category, value, results);
        }
    }

    // Range searching (e.g., CGPA range)
    public List<Student> searchByCGPARange(StudentBST bst, double minCGPA, double maxCGPA) {
        List<Student> results = new ArrayList<>();
        searchByCGPARangeRecursive(bst.getRoot(), minCGPA, maxCGPA, results);
        return results;
    }

    private void searchByCGPARangeRecursive(BSTNode node, double minCGPA, double maxCGPA, List<Student> results) {
        if (node != null) {
            if (node.student.cgpa >= minCGPA && node.student.cgpa <= maxCGPA) {
                results.add(node.student);
            }
            searchByCGPARangeRecursive(node.left, minCGPA, maxCGPA, results);
            searchByCGPARangeRecursive(node.right, minCGPA, maxCGPA, results);
        }
    }
}


// Module 3: Sorting
class StudentSorter {
    private List<Student> students;

    public StudentSorter(StudentBST studentBST) {
        this.students = new ArrayList<>();
        studentBST.inOrderTraversalToList(studentBST.root, students);
    }

    // Sort by a single field
    public void sortByField(String field, boolean ascending) {
        Comparator<Student> comparator = getComparator(field, ascending);
        if (comparator != null) {
            students.sort(comparator);
        }
    }

    // Multi-field sorting
    public void sortByFields(List<String> fields, List<Boolean> orders) {
        students.sort((s1, s2) -> {
            for (int i = 0; i < fields.size(); i++) {
                Comparator<Student> comparator = getComparator(fields.get(i), orders.get(i));
                int result = comparator.compare(s1, s2);
                if (result != 0) {
                    return result;
                }
            }
            return 0;
        });
    }

    private Comparator<Student> getComparator(String field, boolean ascending) {
        Comparator<Student> comparator = null;
        switch (field.toLowerCase()) {
            case "matricid":
                comparator = Comparator.comparing(s -> s.matricID);
                break;
            case "name":
                comparator = Comparator.comparing(s -> s.name);
                break;
            case "state":
                comparator = Comparator.comparing(s -> s.state);
                break;
            case "cgpa":
                comparator = Comparator.comparingDouble(s -> s.cgpa);
                break;
        }
        return ascending ? comparator : comparator.reversed();
    }

    public List<Student> getSortedStudents() {
        return students;
    }
}

class StudentStatistics {

    // Get total number of students
    public int getTotalStudents(StudentBST bst) {
        return bst.getRoot() == null ? 0 : bst.getRoot().subtreeSize;
    }

    // Total number of students for each programme
    public int getTotalStudentsByProgramme(StudentBST bst, String programme) {
        return countByProgrammeRecursive(bst.getRoot(), programme);
    }

    private int countByProgrammeRecursive(BSTNode node, String programme) {
        if (node == null) return 0;
        int count = node.student.programme.equalsIgnoreCase(programme) ? 1 : 0;
        return count + countByProgrammeRecursive(node.left, programme) + countByProgrammeRecursive(node.right, programme);
    }

    // Total number of students from each state
    public int getTotalStudentsByState(StudentBST bst, String state) {
        return countByStateRecursive(bst.getRoot(), state);
    }

    private int countByStateRecursive(BSTNode node, String state) {
        if (node == null) return 0;
        int count = node.student.state.equalsIgnoreCase(state) ? 1 : 0;
        return count + countByStateRecursive(node.left, state) + countByStateRecursive(node.right, state);
    }

    // Total number of students within a CGPA range
    public int getTotalStudentsByCGPARange(StudentBST bst, double min, double max) {
        return countByCGPARangeRecursive(bst.getRoot(), min, max);
    }

    private int countByCGPARangeRecursive(BSTNode node, double min, double max) {
        if (node == null) return 0;
        int count = (node.student.cgpa >= min && node.student.cgpa <= max) ? 1 : 0;
        return count + countByCGPARangeRecursive(node.left, min, max) + countByCGPARangeRecursive(node.right, min, max);
    }

    // Height of the BST
    public int getBSTHeight(StudentBST bst) {
        return calculateHeightRecursive(bst.getRoot());
    }

    private int calculateHeightRecursive(BSTNode node) {
        if (node == null) return 0;
        return 1 + Math.max(calculateHeightRecursive(node.left), calculateHeightRecursive(node.right));
    }

    // Balance factor at the root
    public int getBalanceFactor(StudentBST bst) {
        BSTNode root = bst.getRoot();
        if (root == null) return 0;
        return calculateHeightRecursive(root.left) - calculateHeightRecursive(root.right);
    }
}


// Module 5: UI and Main Method
public class FSKTMStudentEnrollment {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        StudentBST studentBST = manager.students;
        Scanner scanner = new Scanner(System.in);
        StudentSearchEngine searchEngine = new StudentSearchEngine();
        boolean running = true;

        while (running) {
            System.out.println("Welcome to FSKTM Student Enrolment System");
            System.out.println("-----------------------------------------------------------");
            System.out.println("1. Save/Load Records");
            System.out.println("2. Insert Student");
            System.out.println("3. Delete Student");
            System.out.println("4. Search Student");
            System.out.println("5. Sort Student Records");
            System.out.println("6. Show Statistics");
            System.out.println("7. History");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.println("Action: Save or Load? (Enter 'save' or 'load')");
                    String option = scanner.nextLine();
                    System.out.println("Enter filename: ");
                    String filename = scanner.nextLine();
                    if (option.equalsIgnoreCase("save")) {
                        // Placeholder for save functionality
                        manager.saveToCSV(filename);
                    } else if (option.equalsIgnoreCase("load")) {
                        // Placeholder for load functionality
                        manager.loadFromCSV(filename);
                    } else {
                        System.out.println("Invalid option. Please enter 'save' or 'load'.");
                    }
                    break;
                case 2:
                    System.out.println("Enter student details:");
                    System.out.print("Matric ID: ");
                    String matricID = scanner.nextLine();
                    System.out.print("Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Street: ");
                    String street = scanner.nextLine();
                    System.out.print("City: ");
                    String city = scanner.nextLine();
                    System.out.print("State: ");
                    String state = scanner.nextLine();
                    System.out.print("District: ");
                    String district = scanner.nextLine();
                    System.out.print("Postcode: ");
                    String postcode = scanner.nextLine();
                    System.out.print("Programme: ");
                    String programme = scanner.nextLine();
                    System.out.print("CGPA: ");
                    double cgpa = scanner.nextDouble();
                    scanner.nextLine(); // Consume newline

                    Student student = new Student(matricID, name, street, city, state, district, postcode, programme, cgpa);
                    studentBST.insert(student);
                    System.out.println("Student added successfully.");
                    break;
                case 3:
                    System.out.print("Enter student matric ID to delete: ");
                    String deleteID = scanner.nextLine();
                    studentBST.delete(deleteID);
                    System.out.println("Student deleted successfully.");
                    break;
                case 4:
                    System.out.println("=== Student Search Menu ===");
                    System.out.println("1. Search by Matric ID");
                    System.out.println("2. Search by Exact Name");
                    System.out.println("3. Search by Partial Name");
                    System.out.println("4. Search by Programme");
                    System.out.println("5. Search by CGPA Range");
                    System.out.print("Enter your choice: ");
                    int searchChoice = Integer.parseInt(scanner.nextLine());

                    switch (searchChoice) {
                        case 1:
                            System.out.print("Enter student matric ID to search: ");
                            String searchID = scanner.nextLine();
                            Student foundStudent = studentBST.search(searchID);
                            if (foundStudent != null) {
                                System.out.println("Student found: " + foundStudent);
                            } else {
                                System.out.println("Student not found.");
                            }
                            break;

                        case 2:
                            System.out.print("Enter full name to search for: ");
                            String fullName = scanner.nextLine();
                            List<Student> nameResults = searchEngine.searchByName(studentBST, fullName);
                            outputTarget(nameResults);
                            break;

                        case 3:
                            System.out.print("Enter partial name to search for: ");
                            String partialName = scanner.nextLine();
                            List<Student> partialResults = searchEngine.searchByPartialName(studentBST, partialName);
                            outputTarget(partialResults);
                            break;

                        case 4:
                            System.out.print("Enter programme to search for: ");
                            String programmeInput = scanner.nextLine();
                            List<Student> programmeResults = searchEngine.searchByCategory(studentBST, "programme", programmeInput);
                            outputTarget(programmeResults);
                            break;

                        case 5:
                            System.out.print("Enter minimum CGPA: ");
                            double minCGPA = Double.parseDouble(scanner.nextLine());
                            System.out.print("Enter maximum CGPA: ");
                            double maxCGPA = Double.parseDouble(scanner.nextLine());
                            List<Student> cgpaResults = searchEngine.searchByCGPARange(studentBST, minCGPA, maxCGPA);
                            outputTarget(cgpaResults);
                            break;

                        default:
                            System.out.println("Invalid search option.");
                    }
                    break;

                case 5:
                    StudentSorter sorter = new StudentSorter(studentBST);
                    List<String> selectedFields = new ArrayList<>();
                    List<Boolean> sortOrders = new ArrayList<>();

                    while (true) {
                        System.out.println("Choose which fields to sort. Current selection: " + getSortDescription(selectedFields, sortOrders));
                        System.out.println("1. Matric ID");
                        System.out.println("2. Name");
                        System.out.println("3. State");
                        System.out.println("4. Programme");
                        System.out.println("5. CGPA");
                        System.out.println("6. Done selecting fields");

                        System.out.print("Enter your choice (1-6): ");
                        int fieldChoice = Integer.parseInt(scanner.nextLine());

                        if (fieldChoice == 6) break;

                        String field = switch (fieldChoice) {
                            case 1 -> "matricid";
                            case 2 -> "name";
                            case 3 -> "state";
                            case 4 -> "programme";
                            case 5 -> "cgpa";
                            default -> null;
                        };

                        if (field == null) {
                            System.out.println("Invalid choice. Try again.");
                            continue;
                        }

                        System.out.println("You selected [" + field.toUpperCase() + "]. Which order to sort?");
                        System.out.println("1. Ascending");
                        System.out.println("2. Descending");
                        System.out.print("Enter your choice (1-2): ");
                        int orderChoice = Integer.parseInt(scanner.nextLine());

                        boolean ascending = orderChoice == 1;
                        selectedFields.add(field);
                        sortOrders.add(ascending);
                    }

                    if (!selectedFields.isEmpty()) {
                        sorter.sortByFields(selectedFields, sortOrders);
                        System.out.println("\nSorted student list by " + getSortDescription(selectedFields, sortOrders));
                        for (Student s : sorter.getSortedStudents()) {
                            System.out.println("- Matric ID: " + s.matricID + ", Name: " + s.name + ", Programme: " + s.programme + ", CGPA: " + s.cgpa);
                        }
                    } else {
                        System.out.println("No fields selected. Sorting cancelled.");
                    }
                    break;

                case 6:
                    StudentStatistics stats = new StudentStatistics();

                    int totalCGPARange = stats.getTotalStudentsByCGPARange(studentBST, 3.50, 3.99);
                    int totalAI = stats.getTotalStudentsByProgramme(studentBST, "AI");
                    int totalSE = stats.getTotalStudentsByProgramme(studentBST, "SE");
                    int totalMM = stats.getTotalStudentsByProgramme(studentBST, "MM");

                    int totalAI_SE = totalAI + totalSE;
                    int totalAI_SE_MM = totalAI + totalSE + totalMM;

                    int height = stats.getBSTHeight(studentBST);
                    int balance = stats.getBalanceFactor(studentBST);

                    System.out.println("Students with CGPA between 3.50 and 3.99: " + totalCGPARange);
                    System.out.println("Students who apply for AI: " + totalAI);
                    System.out.println("Students who apply for AI and SE: " + totalAI_SE);
                    System.out.println("Students who apply for AI, SE, and MM: " + totalAI_SE_MM);
                    System.out.println("BST height: " + height);
                    System.out.println("Balance factor at root: " + balance +
                            (balance > 0 ? " (Left-heavy)" : balance < 0 ? " (Right-heavy)" : " (Balanced)"));
                    break;


                case 7:
                    System.out.println("History functionality not implemented yet.");
                    break;
                case 8:
                    running = false;
                    System.out.println("Exiting system...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }

    private static void outputTarget(List<Student> programmeResults) {
        if (!programmeResults.isEmpty()) {
            System.out.println("Results: " + programmeResults.size() + " students found");
            for (Student s : programmeResults) {
                System.out.printf("- Matric ID: %s, Name: %s, Programme: %s, CGPA: %.2f%n",
                        s.matricID, s.name, s.programme, s.cgpa);
            }
        } else {
            System.out.println("Search ended. Student not found.");
        }
    }

    private static String getSortDescription(List<String> fields, List<Boolean> orders) {
        if (fields.isEmpty()) return "[None]";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < fields.size(); i++) {
            sb.append("[").append(fields.get(i).toUpperCase()).append("] (")
                    .append(orders.get(i) ? "Ascending" : "Descending").append(")");
            if (i < fields.size() - 1) sb.append(", ");
        }
        return sb.toString();
    }

}

class StudentManager {
    public StudentBST students = new StudentBST();


    public void loadFromCSV(String filename) {
        if (students.size() == 0)
            System.out.println("*Loading from file");
        else
            System.out.println("*Loading again");

        File file = new File(filename);
        if (!file.exists()) {
            System.out.println("File not found.");
            return;
        }

        int duplicates = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(file));) {
            br.readLine();

            String line;
            while ((line = br.readLine()) != null) {
                Student newStudent = new Student(line);
                if (students.search(newStudent.matricID) != null)
                    duplicates++;
                else
                    students.insert(new Student(line));
            }
            System.out.println("Loading " + students.size() + " students from file: " + filename);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        if (duplicates > 0)
            System.out.println("There are " + duplicates + " duplicate records. Added " + (duplicates - students.size()) + " students.");
        else
            System.out.println("Added " + students.size() + " students");
    }

    public void saveToCSV(String filename) {
        File file = new File(filename);
        List<Student> studentsList = new ArrayList<>();
        students.inOrderTraversalToList(students.root, studentsList);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            System.out.println("*Saving data to file");
            bw.write("matricID,name,street,city,state,district,postcode,programme,cgpa");
            bw.newLine();

            int count = 0;
            for (Student s : studentsList) {
                bw.write(String.join(",",
                        s.matricID,
                        s.name,
                        s.street,
                        s.city,
                        s.state,
                        s.district,
                        s.postcode,
                        s.programme,
                        String.valueOf(s.cgpa)
                ));
                bw.newLine();
                count++;
            }

            System.out.println("Saving " + count + " students to: " + filename);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}