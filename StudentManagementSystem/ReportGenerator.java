package Codes.Labs.StudentManagementSystem;

import java.util.ArrayList;

public class ReportGenerator {

    public static void generateStudentReport(String studentId, StudentManager sm, EnrollmentManager em, CourseManager cm) {
        Student s = sm.findStudent(studentId);
        if (s == null) {
            System.out.println("Student not found: " + studentId);
            return;
        }
        System.out.println("--- Student Report ---");
        System.out.println(s);
        ArrayList<Enrollment> enrolls = em.getEnrollmentsByStudent(studentId);
        if (enrolls.isEmpty()) System.out.println("No enrollments.");
        else {
            System.out.println("Enrollments:");
            for (Enrollment e : enrolls) {
                Course c = cm.findCourse(e.getCourseCode());
                String courseName = c == null ? e.getCourseCode() : c.getCourseName();
                System.out.printf("%s (%s) - Semester: %s - Grade: %s\n", e.getCourseCode(), courseName, e.getSemester(), e.getGrade());
            }
        }
        double gpa = em.calculateStudentGpa(studentId);
        System.out.printf("Calculated GPA (from enrollments): %.2f\n", gpa);
    }

    public static void generateCourseReport(String courseCode, CourseManager cm, EnrollmentManager em, StudentManager sm) {
        Course c = cm.findCourse(courseCode);
        if (c == null) {
            System.out.println("Course not found: " + courseCode);
            return;
        }
        System.out.println("--- Course Report ---");
        System.out.println(c);
        ArrayList<Enrollment> enrolls = em.getEnrollmentsByCourse(courseCode);
        if (enrolls.isEmpty()) System.out.println("No enrollments.");
        else {
            System.out.println("Enrolled Students:");
            double sumPoints = 0.0; int countPoints = 0;
            for (Enrollment e : enrolls) {
                Student s = sm.findStudent(e.getStudentId());
                String name = s == null ? e.getStudentId() : s.getFullName();
                System.out.printf("%s - %s - Grade: %s\n", e.getStudentId(), name, e.getGrade());
                if (e.getGrade() != null) { sumPoints += e.getGradePoints(); countPoints++; }
            }
            double avg = countPoints == 0 ? 0.0 : sumPoints / countPoints;
            System.out.printf("Average grade points: %.2f\n", avg);
        }
    }

    public static void generateMajorReport(String major, StudentManager sm) {
        System.out.println("--- Major Report: " + major + " ---");
        ArrayList<Student> students = sm.getStudentsByMajor(major);
        if (students.isEmpty()) { System.out.println("No students in major."); return; }
        for (Student s : students) System.out.println(s);
        System.out.printf("Average GPA for %s: %.2f\n", major, sm.getAverageGpaByMajor(major));
    }

    public static void generateHonorRollReport(StudentManager sm, double minGpa) {
        System.out.println("--- Honor Roll (GPA >= " + minGpa + ") ---");
        ArrayList<Student> honors = sm.getHonorStudents(minGpa);
        if (honors.isEmpty()) { System.out.println("No honor students."); return; }
        for (Student s : honors) System.out.println(s);
    }
}
