package Codes.Labs.StudentManagementSystem;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementSystemMain {
    public static void main(String[] args) {
        StudentManager sm = new StudentManager();
        CourseManager cm = new CourseManager();
        EnrollmentManager em = new EnrollmentManager(cm, sm);

        // Sample students (10)
        sm.addStudent(new Student("S001","Alice","Anderson","alice@uni.edu",3.8,"Computer Science",3));
        sm.addStudent(new Student("S002","Bob","Brown","bob@uni.edu",3.2,"Mathematics",2));
        sm.addStudent(new Student("S003","Carol","Clark","carol@uni.edu",3.9,"Computer Science",4));
        sm.addStudent(new Student("S004","Dave","Dawson","dave@uni.edu",2.9,"Physics",1));
        sm.addStudent(new Student("S005","Eve","Edwards","eve@uni.edu",3.5,"Computer Science",2));
        sm.addStudent(new Student("S006","Frank","Foster","frank@uni.edu",2.7,"Mathematics",1));
        sm.addStudent(new Student("S007","Grace","Green","grace@uni.edu",3.6,"Biology",3));
        sm.addStudent(new Student("S008","Hank","Hill","hank@uni.edu",3.0,"Chemistry",2));
        sm.addStudent(new Student("S009","Ivy","Iverson","ivy@uni.edu",3.85,"Computer Science",4));
        sm.addStudent(new Student("S010","Jack","Johnson","jack@uni.edu",2.5,"Physics",1));

        // Sample courses (5)
        cm.addCourse(new Course("CISC3130","Software Engineering",3,"Dr. Smith",30));
        cm.addCourse(new Course("CISC1010","Intro to CS",4,"Dr. Allen",50));
        cm.addCourse(new Course("MATH1010","Calculus I",4,"Dr. Lee",60));
        cm.addCourse(new Course("PHYS1000","Physics I",4,"Dr. Kim",40));
        cm.addCourse(new Course("CHEM1000","Chemistry I",4,"Dr. Zhao",35));

        // Enrollments
        try {
            em.enrollStudent("S001","CISC3130","Fall 2024");
            em.enrollStudent("S003","CISC3130","Fall 2024");
            em.enrollStudent("S005","CISC3130","Fall 2024");
            em.enrollStudent("S002","MATH1010","Fall 2024");
            em.enrollStudent("S006","MATH1010","Fall 2024");
            em.enrollStudent("S004","PHYS1000","Fall 2024");
            em.enrollStudent("S010","PHYS1000","Fall 2024");
            em.enrollStudent("S008","CHEM1000","Fall 2024");
        } catch (Exception ex) {
            System.out.println("Enrollment error: " + ex.getMessage());
        }

        // Assign some grades
        try {
            em.assignGrade("E1","A");
            em.assignGrade("E2","B");
            em.assignGrade("E3","A");
            em.assignGrade("E4","C");
            em.assignGrade("E5","B");
            em.assignGrade("E6","B");
            em.assignGrade("E7","D");
        } catch (Exception ex) {
            // ignore
        }

        // Demonstrate generic data structures
        GenericStack<String> stack = new GenericStack<>();
        stack.push("First"); stack.push("Second");
        System.out.println("Stack pop: " + stack.pop());

        GenericQueue<Integer> queue = new GenericQueue<>();
        queue.enqueue(10); queue.enqueue(20);
        System.out.println("Queue dequeue: " + queue.dequeue());

        // Use utilities
        ArrayList<Student> all = sm.getAllStudents();
        Student top = ArrayListUtils.findMax(all);
        System.out.println("Top student by GPA: " + top.getFullName() + " (" + top.getGpa() + ")");

        // Simple menu
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("\n--- Student Management ---");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Find Student");
            System.out.println("4. List All Students");
            System.out.println("5. Add Course");
            System.out.println("6. Enroll Student in Course");
            System.out.println("7. Assign Grade");
            System.out.println("8. Calculate Student GPA");
            System.out.println("9. Generate Reports");
            System.out.println("10. Exit");
            System.out.print("Choice: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    System.out.print("ID: "); String id = scanner.nextLine().trim();
                    System.out.print("First Name: "); String fn = scanner.nextLine().trim();
                    System.out.print("Last Name: "); String ln = scanner.nextLine().trim();
                    System.out.print("Email: "); String eml = scanner.nextLine().trim();
                    System.out.print("GPA: "); double gpa = Double.parseDouble(scanner.nextLine().trim());
                    System.out.print("Major: "); String maj = scanner.nextLine().trim();
                    System.out.print("Year (1-4): "); int yr = Integer.parseInt(scanner.nextLine().trim());
                    try { sm.addStudent(new Student(id,fn,ln,eml,gpa,maj,yr)); System.out.println("Student added."); }
                    catch (Exception ex) { System.out.println("Error: " + ex.getMessage()); }
                    break;
                case "2":
                    System.out.print("Student ID to remove: "); String rid = scanner.nextLine().trim();
                    if (sm.removeStudent(rid)) System.out.println("Removed."); else System.out.println("Not found.");
                    break;
                case "3":
                    System.out.print("Student ID to find: "); String fid = scanner.nextLine().trim();
                    Student found = sm.findStudent(fid);
                    System.out.println(found == null ? "Not found." : found);
                    break;
                case "4":
                    sm.printAllStudents();
                    break;
                case "5":
                    System.out.print("Course code: "); String cc = scanner.nextLine().trim();
                    System.out.print("Course name: "); String cn = scanner.nextLine().trim();
                    System.out.print("Credits: "); int cr = Integer.parseInt(scanner.nextLine().trim());
                    System.out.print("Instructor: "); String instr = scanner.nextLine().trim();
                    System.out.print("Max enrollment: "); int max = Integer.parseInt(scanner.nextLine().trim());
                    try { cm.addCourse(new Course(cc,cn,cr,instr,max)); System.out.println("Course added."); }
                    catch (Exception ex) { System.out.println("Error: " + ex.getMessage()); }
                    break;
                case "6":
                    System.out.print("Student ID: "); String sid = scanner.nextLine().trim();
                    System.out.print("Course code: "); String ccode = scanner.nextLine().trim();
                    System.out.print("Semester: "); String sem = scanner.nextLine().trim();
                    try { em.enrollStudent(sid, ccode, sem); System.out.println("Enrolled."); }
                    catch (Exception ex) { System.out.println("Error: " + ex.getMessage()); }
                    break;
                case "7":
                    System.out.print("Enrollment ID: "); String eid = scanner.nextLine().trim();
                    System.out.print("Grade (A/B/C/D/F): "); String grade = scanner.nextLine().trim().toUpperCase();
                    try { em.assignGrade(eid, grade); System.out.println("Grade assigned."); }
                    catch (Exception ex) { System.out.println("Error: " + ex.getMessage()); }
                    break;
                case "8":
                    System.out.print("Student ID: "); String sg = scanner.nextLine().trim();
                    double sgpa = em.calculateStudentGpa(sg);
                    System.out.printf("GPA: %.2f\n", sgpa);
                    break;
                case "9":
                    System.out.println("Reports: 1) Student 2) Course 3) Major 4) Honor Roll");
                    System.out.print("Choice: "); String r = scanner.nextLine().trim();
                    switch (r) {
                        case "1": System.out.print("Student ID: "); String rs = scanner.nextLine().trim(); ReportGenerator.generateStudentReport(rs, sm, em, cm); break;
                        case "2": System.out.print("Course code: "); String rc = scanner.nextLine().trim(); ReportGenerator.generateCourseReport(rc, cm, em, sm); break;
                        case "3": System.out.print("Major: "); String rm = scanner.nextLine().trim(); ReportGenerator.generateMajorReport(rm, sm); break;
                        case "4": System.out.print("Min GPA: "); double min = Double.parseDouble(scanner.nextLine().trim()); ReportGenerator.generateHonorRollReport(sm, min); break;
                        default: System.out.println("Invalid report choice.");
                    }
                    break;
                case "10": running = false; break;
                default: System.out.println("Invalid choice.");
            }
        }

        scanner.close();
    }
}
