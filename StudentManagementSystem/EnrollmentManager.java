package Codes.Labs.StudentManagementSystem;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class EnrollmentManager {
    private ArrayList<Enrollment> enrollments = new ArrayList<>();
    private CourseManager courseManager;
    private StudentManager studentManager;

    public EnrollmentManager() {}

    public EnrollmentManager(CourseManager courseManager, StudentManager studentManager) {
        this.courseManager = courseManager;
        this.studentManager = studentManager;
    }

    public void setCourseManager(CourseManager cm) { this.courseManager = cm; }
    public void setStudentManager(StudentManager sm) { this.studentManager = sm; }

    public void enrollStudent(String studentId, String courseCode, String semester) {
        if (studentManager == null || courseManager == null) throw new IllegalStateException("Managers not set");
        if (studentManager.findStudent(studentId) == null) throw new IllegalArgumentException("Student not found");
        Course c = courseManager.findCourse(courseCode);
        if (c == null) throw new IllegalArgumentException("Course not found");

        int enrolled = getEnrollmentCount(courseCode);
        if (enrolled >= c.getMaxEnrollment()) throw new IllegalStateException("Course at capacity");

        for (Enrollment e : enrollments) {
            if (studentId.equals(e.getStudentId()) && courseCode.equals(e.getCourseCode()) && semester.equals(e.getSemester()))
                throw new IllegalStateException("Student already enrolled in this course for the semester");
        }

        String id = "E" + (enrollments.size() + 1);
        Enrollment en = new Enrollment(id, studentId, courseCode, semester);
        enrollments.add(en);
    }

    public boolean dropEnrollment(String enrollmentId) {
        Enrollment e = findEnrollment(enrollmentId);
        if (e == null) return false;
        return enrollments.remove(e);
    }

    public Enrollment findEnrollment(String enrollmentId) {
        if (enrollmentId == null) return null;
        for (Enrollment e : enrollments) if (enrollmentId.equals(e.getEnrollmentId())) return e;
        return null;
    }

    public ArrayList<Enrollment> getEnrollmentsByStudent(String studentId) {
        ArrayList<Enrollment> res = new ArrayList<>();
        for (Enrollment e : enrollments) if (studentId.equals(e.getStudentId())) res.add(e);
        return res;
    }

    public ArrayList<Enrollment> getEnrollmentsByCourse(String courseCode) {
        ArrayList<Enrollment> res = new ArrayList<>();
        for (Enrollment e : enrollments) if (courseCode.equals(e.getCourseCode())) res.add(e);
        return res;
    }

    public void assignGrade(String enrollmentId, String grade) {
        if (grade == null) throw new IllegalArgumentException("Grade cannot be null");
        grade = grade.toUpperCase();
        Set<String> allowed = new HashSet<>();
        allowed.add("A"); allowed.add("B"); allowed.add("C"); allowed.add("D"); allowed.add("F");
        if (!allowed.contains(grade)) throw new IllegalArgumentException("Invalid grade");
        Enrollment e = findEnrollment(enrollmentId);
        if (e == null) throw new IllegalArgumentException("Enrollment not found");
        e.setGrade(grade);
    }

    public double calculateStudentGpa(String studentId) {
        double totalPoints = 0.0;
        int totalCredits = 0;
        for (Enrollment e : enrollments) {
            if (!studentId.equals(e.getStudentId())) continue;
            if (e.getGrade() == null) continue;
            Course c = courseManager.findCourse(e.getCourseCode());
            if (c == null) continue;
            totalPoints += e.getGradePoints() * c.getCredits();
            totalCredits += c.getCredits();
        }
        return totalCredits == 0 ? 0.0 : totalPoints / totalCredits;
    }

    public ArrayList<String> getStudentsInCourse(String courseCode) {
        ArrayList<String> res = new ArrayList<>();
        for (Enrollment e : enrollments) if (courseCode.equals(e.getCourseCode())) res.add(e.getStudentId());
        return res;
    }

    public int getEnrollmentCount(String courseCode) {
        int count = 0;
        for (Enrollment e : enrollments) if (courseCode.equals(e.getCourseCode())) count++;
        return count;
    }

    public void printAllEnrollments() {
        System.out.printf("%-6s | %-6s | %-8s | %-12s | %-5s\n", "EID", "SID", "Course", "Semester", "Grade");
        System.out.println("------------------------------------------------------");
        for (Enrollment e : enrollments) {
            System.out.printf("%-6s | %-6s | %-8s | %-12s | %-5s\n",
                    e.getEnrollmentId(), e.getStudentId(), e.getCourseCode(), e.getSemester(), e.getGrade());
        }
    }
}
