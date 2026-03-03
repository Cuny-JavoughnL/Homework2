package Codes.Labs.StudentManagementSystem;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

public class ArrayListOperationsDemo {
    public static void main(String[] args) {
        Student[] arr = new Student[] {
                new Student("S001","Alice","Anderson","a@x.com",3.8,"Computer Science",3),
                new Student("S002","Bob","Brown","b@x.com",3.2,"Mathematics",2),
                new Student("S003","Carol","Clark","c@x.com",3.9,"Computer Science",4)
        };

        ArrayList<Student> list = new ArrayList<>(Arrays.asList(arr));
        list.add(new Student("S004","Dave","Dawson","d@x.com",2.9,"Physics",1));
        list.remove(1);

        Student[] backToArray = list.toArray(new Student[0]);

        ArrayList<Student> sub = new ArrayList<>(list.subList(0, Math.min(2, list.size())));
        // modifications to sub do NOT affect original since we created a new ArrayList

        // Sort by GPA descending
        Collections.sort(list, Comparator.comparingDouble(Student::getGpa).reversed());

        // Sort by last name
        Collections.sort(list, Comparator.comparing(Student::getLastName));

        // Searching
        Student key = list.get(0);
        int idx = list.indexOf(key);
        boolean exists = list.contains(key);

        Collections.sort(list, Comparator.comparing(Student::getStudentId));
        int bs = Collections.binarySearch(list, key, Comparator.comparing(Student::getStudentId));

        System.out.println("Array -> ArrayList -> back to array demo complete.");
    }
}
