package Codes.Labs.StudentManagementSystem;

import java.util.Objects;

public class Student implements Comparable<Student> {
    private String studentId;
    private String firstName;
    private String lastName;
    private String email;
    private double gpa;
    private String major;
    private int year;

    public Student(String studentId, String firstName, String lastName, String email,
                   double gpa, String major, int year) {
        if (studentId == null) throw new IllegalArgumentException("studentId cannot be null");
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        setGpa(gpa);
        this.major = major;
        setYear(year);
    }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public double getGpa() { return gpa; }
    public void setGpa(double gpa) {
        if (gpa < 0.0 || gpa > 4.0) throw new IllegalArgumentException("GPA must be between 0.0 and 4.0");
        this.gpa = gpa;
    }

    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }

    public int getYear() { return year; }
    public void setYear(int year) {
        if (year < 1 || year > 4) throw new IllegalArgumentException("Year must be 1-4");
        this.year = year;
    }

    public String getFullName() { return (firstName == null ? "" : firstName) + " " + (lastName == null ? "" : lastName); }

    @Override
    public String toString() {
        return String.format("%s | %s | %s | %s | %.2f | %d",
                studentId, getFullName().trim(), email, major, gpa, year);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Student other = (Student) obj;
        return Objects.equals(studentId, other.studentId);
    }

    @Override
    public int hashCode() { return Objects.hash(studentId); }

    @Override
    public int compareTo(Student other) {
        if (other == null) return 1;
        int cmp = Double.compare(other.gpa, this.gpa); // higher GPA first
        if (cmp != 0) return cmp;
        cmp = this.lastName == null ? (other.lastName == null ? 0 : -1) : this.lastName.compareTo(other.lastName);
        if (cmp != 0) return cmp;
        return this.firstName == null ? (other.firstName == null ? 0 : -1) : this.firstName.compareTo(other.firstName);
    }
}
