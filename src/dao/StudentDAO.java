package dao;

import model.Student;
import java.util.*;
import java.util.stream.Collectors;

public class StudentDAO {
    private List<Student> students;
    private int nextId;

    public StudentDAO() {
        students = new ArrayList<>();
        nextId = 1;
        // Add sample data
        initializeSampleData();
    }

    private void initializeSampleData() {
        addStudent(new Student(nextId++, "John Doe", "john@university.edu", "Computer Science", 2023, 3.8));
        addStudent(new Student(nextId++, "Jane Smith", "jane@university.edu", "Electrical Engineering", 2022, 3.9));
        addStudent(new Student(nextId++, "Bob Johnson", "bob@university.edu", "Mechanical Engineering", 2024, 3.5));
        addStudent(new Student(nextId++, "Alice Brown", "alice@university.edu", "Civil Engineering", 2023, 3.7));
        addStudent(new Student(nextId++, "Charlie Wilson", "charlie@university.edu", "Software Engineering", 2022, 3.6));
    }

    // Create
    public boolean addStudent(Student student) {
        student.setId(nextId++);
        return students.add(student);
    }

    // Read All
    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    // Read by ID
    public Student getStudentById(int id) {
        return students.stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // Read by ID Range
    public List<Student> getStudentsByIdRange(int startId, int endId) {
        return students.stream()
                .filter(s -> s.getId() >= startId && s.getId() <= endId)
                .collect(Collectors.toList());
    }

    // Update
    public boolean updateStudent(Student student) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == student.getId()) {
                students.set(i, student);
                return true;
            }
        }
        return false;
    }

    // Delete
    public boolean deleteStudent(int id) {
        return students.removeIf(s -> s.getId() == id);
    }
}