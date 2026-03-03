package Codes.Labs.StudentManagementSystem;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        if (student == null) throw new IllegalArgumentException("Student cannot be null");
        if (findStudent(student.getStudentId()) != null) throw new IllegalArgumentException("Duplicate studentId");
        students.add(student);
    }

    public boolean removeStudent(String studentId) {
        Student s = findStudent(studentId);
        if (s == null) return false;
        return students.remove(s);
    }

    public Student findStudent(String studentId) {
        if (studentId == null) return null;
        for (Student s : students) if (studentId.equals(s.getStudentId())) return s;
        return null;
    }

    public ArrayList<Student> getStudentsByMajor(String major) {
        ArrayList<Student> res = new ArrayList<>();
        if (major == null) return res;
        for (Student s : students) if (major.equalsIgnoreCase(s.getMajor())) res.add(s);
        return res;
    }

    public ArrayList<Student> getStudentsByYear(int year) {
        ArrayList<Student> res = new ArrayList<>();
        for (Student s : students) if (s.getYear() == year) res.add(s);
        return res;
    }

    public ArrayList<Student> getHonorStudents(double minGpa) {
        ArrayList<Student> res = new ArrayList<>();
        for (Student s : students) if (s.getGpa() >= minGpa) res.add(s);
        return res;
    }

    public double getAverageGpa() {
        if (students.isEmpty()) return 0.0;
        double sum = 0.0;
        for (Student s : students) sum += s.getGpa();
        return sum / students.size();
    }

    public double getAverageGpaByMajor(String major) {
        double sum = 0.0; int count = 0;
        if (major == null) return 0.0;
        for (Student s : students) if (major.equalsIgnoreCase(s.getMajor())) { sum += s.getGpa(); count++; }
        return count == 0 ? 0.0 : sum / count;
    }

    public void printAllStudents() {
        System.out.printf("%-6s | %-20s | %-25s | %-15s | %-4s | %-6s\n", "ID", "Name", "Email", "Major", "GPA", "Year");
        System.out.println("--------------------------------------------------------------------------------------------");
        for (Student s : students) {
            System.out.printf("%-6s | %-20s | %-25s | %-15s | %-4.2f | %-6d\n",
                    s.getStudentId(), s.getFullName(), s.getEmail(), s.getMajor(), s.getGpa(), s.getYear());
        }
    }

    public int getTotalStudents() { return students.size(); }

    public ArrayList<String> getAllMajors() {
        Set<String> set = new HashSet<>();
        for (Student s : students) if (s.getMajor() != null) set.add(s.getMajor());
        return new ArrayList<>(set);
    }

    public ArrayList<Student> getAllStudents() { return new ArrayList<>(students); }
}
