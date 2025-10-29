import java.io.*;
import java.util.*;

class AutoboxingSum {
    // Part a: Sum of Integers Using Autoboxing and Unboxing
    public static int sumOfIntegers(List<String> strNumbers) {
        List<Integer> numbers = new ArrayList<>();
        for (String s : strNumbers) {
            // Parsing string to int and autoboxing to Integer
            numbers.add(Integer.parseInt(s));
        }
        int sum = 0;
        // Unboxing Integer to int while summing
        for (Integer num : numbers) {
            sum += num;
        }
        return sum;
    }
}

class Student implements Serializable {
    private static final long serialVersionUID = 1L;
    String studentID;
    String name;
    String grade;

    Student(String studentID, String name, String grade) {
        this.studentID = studentID;
        this.name = name;
        this.grade = grade;
    }

    public String toString() {
        return "StudentID: " + studentID + ", Name: " + name + ", Grade: " + grade;
    }
}

class SerializationDemo {
    // Part b: Serialization of a Student object
    public static void serializeStudent(Student student, String fileName) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(student);
        }
    }

    // Part b: Deserialization of a Student object
    public static Student deserializeStudent(String fileName) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            return (Student) ois.readObject();
        }
    }
}

class Employee {
    String name;
    String id;
    String designation;
    double salary;

    Employee(String name, String id, String designation, double salary) {
        this.name = name;
        this.id = id;
        this.designation = designation;
        this.salary = salary;
    }

    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Designation: " + designation + ", Salary: " + salary;
    }
}

public class EmployeeManagement {
    private static final String FILE_NAME = "employees.txt";
    private static Scanner scanner = new Scanner(System.in);

    // Part c: Menu-based Employee Management System using file handling
    public static void addEmployee() {
        System.out.print("Enter Employee Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Employee ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Employee Designation: ");
        String designation = scanner.nextLine();
        System.out.print("Enter Employee Salary: ");
        double salary = Double.parseDouble(scanner.nextLine());

        Employee emp = new Employee(name, id, designation, salary);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(emp.toString());
            bw.newLine();
            System.out.println("Employee added successfully.");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    public static void displayEmployees() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            System.out.println("Employee Records:");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("No employee records found.");
        } catch (IOException e) {
            System.out.println("Error reading from file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // Demonstrate Part a: Autoboxing Sum
        List<String> strNumbers = Arrays.asList("10", "20", "30", "40");
        int totalSum = AutoboxingSum.sumOfIntegers(strNumbers);
        System.out.println("Sum of integers using autoboxing: " + totalSum);

        // Demonstrate Part b: Serialization and Deserialization
        String studentFile = "student.ser";
        Student student = new Student("S001", "John Doe", "A+");
        try {
            SerializationDemo.serializeStudent(student, studentFile);
            System.out.println("Student object serialized.");
            Student deserializedStudent = SerializationDemo.deserializeStudent(studentFile);
            System.out.println("Deserialized Student: " + deserializedStudent);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Serialization error: " + e.getMessage());
        }

        // Part c: Employee Management Menu
        while (true) {
            System.out.println("\nEmployee Management System Menu:");
            System.out.println("1. Add an Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    addEmployee();
                    break;
                case "2":
                    displayEmployees();
                    break;
                case "3":
                    System.out.println("Exiting application.");
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
