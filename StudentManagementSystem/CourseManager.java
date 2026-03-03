package Codes.Labs.StudentManagementSystem;

import java.util.ArrayList;

public class CourseManager {
    private ArrayList<Course> courses = new ArrayList<>();

    public void addCourse(Course course) {
        if (course == null) throw new IllegalArgumentException("Course cannot be null");
        if (findCourse(course.getCourseCode()) != null) throw new IllegalArgumentException("Duplicate course code");
        courses.add(course);
    }

    public Course findCourse(String courseCode) {
        if (courseCode == null) return null;
        for (Course c : courses) if (courseCode.equals(c.getCourseCode())) return c;
        return null;
    }

    public ArrayList<Course> getCoursesByInstructor(String instructor) {
        ArrayList<Course> res = new ArrayList<>();
        if (instructor == null) return res;
        for (Course c : courses) if (instructor.equalsIgnoreCase(c.getInstructor())) res.add(c);
        return res;
    }

    public ArrayList<Course> getAvailableCourses(String studentId, StudentManager studentManager, EnrollmentManager enrollmentManager) {
        ArrayList<Course> res = new ArrayList<>();
        if (studentManager == null || enrollmentManager == null) return res;
        for (Course c : courses) {
            // not already enrolled
            boolean already = false;
            for (Enrollment e : enrollmentManager.getEnrollmentsByStudent(studentId)) {
                if (c.getCourseCode().equals(e.getCourseCode())) { already = true; break; }
            }
            if (already) continue;

            // capacity
            if (enrollmentManager.getEnrollmentCount(c.getCourseCode()) >= c.getMaxEnrollment()) continue;

            // prerequisites
            boolean ok = true;
            for (String pre : c.getPrerequisites()) {
                boolean passed = false;
                for (Enrollment e : enrollmentManager.getEnrollmentsByStudent(studentId)) {
                    if (pre.equals(e.getCourseCode()) && e.isPassing()) { passed = true; break; }
                }
                if (!passed) { ok = false; break; }
            }
            if (ok) res.add(c);
        }
        return res;
    }

    public void printAllCourses() {
        System.out.printf("%-8s | %-30s | %-7s | %-15s | %-5s | %-10s\n", "Code", "Name", "Credits", "Instructor", "Max", "Prereqs");
        System.out.println("---------------------------------------------------------------------------------------------");
        for (Course c : courses) {
            System.out.printf("%-8s | %-30s | %-7d | %-15s | %-5d | %-10s\n",
                    c.getCourseCode(), c.getCourseName(), c.getCredits(), c.getInstructor(), c.getMaxEnrollment(), c.getPrerequisites());
        }
    }

    public int getTotalCourses() { return courses.size(); }
}
