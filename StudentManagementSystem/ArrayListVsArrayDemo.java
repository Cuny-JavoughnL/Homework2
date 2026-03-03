package Codes.Labs.StudentManagementSystem;

import java.util.ArrayList;

public class ArrayListVsArrayDemo {
    public static void main(String[] args) {
        final int N = 10000;
        Student[] arr = new Student[N];
        long t0 = System.nanoTime();
        for (int i = 0; i < N; i++) arr[i] = new Student("S"+i,"F","L","e@x.com",0.0,"Major",1);
        long t1 = System.nanoTime();

        ArrayList<Student> list = new ArrayList<>();
        long t2 = System.nanoTime();
        for (int i = 0; i < N; i++) list.add(new Student("S"+i,"F","L","e@x.com",0.0,"Major",1));
        long t3 = System.nanoTime();

        // random access
        int accesses = 1000;
        long t4 = System.nanoTime();
        for (int i = 0; i < accesses; i++) { Student s = arr[(i * 37) % N]; }
        long t5 = System.nanoTime();
        for (int i = 0; i < accesses; i++) { Student s = list.get((i * 37) % N); }
        long t6 = System.nanoTime();

        System.out.printf("Array build ms: %d, ArrayList build ms: %d\n", (t1-t0)/1_000_000, (t3-t2)/1_000_000);
        System.out.printf("Array access ms: %d, ArrayList access ms: %d\n", (t5-t4)/1_000_000, (t6-t5)/1_000_000);
    }
}
