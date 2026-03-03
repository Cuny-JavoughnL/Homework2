package Codes.Labs.StudentManagementSystem;

import java.util.ArrayList;
import java.util.function.Predicate;

public class GenericUtilsDemo {
    public static void main(String[] args) {
        ArrayList<Integer> ints = new ArrayList<>();
        ints.add(10); ints.add(20); ints.add(30);
        System.out.println("Sum: " + ArrayListUtils.sum(ints));
        System.out.println("Average: " + ArrayListUtils.average(ints));

        ArrayList<Integer> above = ArrayListUtils.filterAbove(ints, 15);
        System.out.println("Above 15: " + above);

        ArrayList<String> s = new ArrayList<>();
        s.add("a"); s.add("b"); s.add("c");
        ArrayListUtils.printList(s);

        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student("S1","Alice","A","a@x",3.5,"CS",2));
        students.add(new Student("S2","Bob","B","b@x",3.9,"CS",3));
        Student max = ArrayListUtils.findMax(students);
        System.out.println("Top student: " + max);

        ArrayList<Student> csOnly = ArrayListUtils.filter(students, (Predicate<Student>) st -> "CS".equalsIgnoreCase(st.getMajor()));
        System.out.println("CS students: " + csOnly);
    }
}
