package Codes.Labs.StudentManagementSystem;

import java.util.ArrayList;

public class GenericCollectionsDemo {
    public static void main(String[] args) {
        GenericStack<String> stack = new GenericStack<>();
        stack.push("First");
        stack.push("Second");
        System.out.println(stack.pop()); // Second

        GenericQueue<Integer> queue = new GenericQueue<>();
        queue.enqueue(10);
        queue.enqueue(20);
        System.out.println(queue.dequeue()); // 10

        ArrayList<Pair<String, Double>> courseGrades = new ArrayList<>();
        courseGrades.add(new Pair<>("CISC3130", 3.7));
        courseGrades.add(new Pair<>("MATH1010", 4.0));
        System.out.println("Course grades: " + courseGrades);

        ArrayList<Pair<Student, Course>> enrollAlt = new ArrayList<>();
        Student s = new Student("S100","Jane","Doe","j@x",3.2,"CS",2);
        Course c = new Course("CISC3130","Software Engineering",3,"Dr. X",30);
        enrollAlt.add(new Pair<>(s, c));
        System.out.println("Alt enrollments: " + enrollAlt);
    }
}
