package Codes.Labs.StudentManagementSystem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.function.Predicate;

public class ArrayListUtils {

    public static <T> void swap(ArrayList<T> list, int index1, int index2) {
        if (list == null) throw new IllegalArgumentException("list is null");
        Collections.swap(list, index1, index2);
    }

    public static <T extends Comparable<T>> T findMax(ArrayList<T> list) {
        if (list == null || list.isEmpty()) return null;
        T max = list.get(0);
        for (T item : list) if (item.compareTo(max) > 0) max = item;
        return max;
    }

    public static <T> ArrayList<T> filter(ArrayList<T> list, Predicate<T> condition) {
        ArrayList<T> res = new ArrayList<>();
        if (list == null || condition == null) return res;
        for (T t : list) if (condition.test(t)) res.add(t);
        return res;
    }

    public static <T> void reverse(ArrayList<T> list) {
        if (list == null) return;
        Collections.reverse(list);
    }

    public static <T> ArrayList<T> merge(ArrayList<T> list1, ArrayList<T> list2) {
        ArrayList<T> res = new ArrayList<>();
        if (list1 != null) res.addAll(list1);
        if (list2 != null) res.addAll(list2);
        return res;
    }

    // Bounded generics for Numbers
    public static <T extends Number> double sum(ArrayList<T> numbers) {
        if (numbers == null || numbers.isEmpty()) return 0.0;
        double s = 0.0;
        for (Number n : numbers) s += n.doubleValue();
        return s;
    }

    public static <T extends Number> double average(ArrayList<T> numbers) {
        if (numbers == null || numbers.isEmpty()) return 0.0;
        return sum(numbers) / numbers.size();
    }

    public static <T extends Number & Comparable<T>> ArrayList<T> filterAbove(ArrayList<T> numbers, T threshold) {
        ArrayList<T> res = new ArrayList<>();
        if (numbers == null || threshold == null) return res;
        for (T n : numbers) if (n.compareTo(threshold) > 0) res.add(n);
        return res;
    }

    // Wildcards
    public static double sumNumbers(ArrayList<? extends Number> numbers) {
        if (numbers == null || numbers.isEmpty()) return 0.0;
        double s = 0.0;
        for (Number n : numbers) s += n.doubleValue();
        return s;
    }

    public static void addNumbers(ArrayList<? super Integer> list) {
        if (list == null) return;
        list.add(1);
        list.add(2);
        list.add(3);
    }

    public static void printList(ArrayList<?> list) {
        if (list == null) return;
        for (Object o : list) System.out.println(o);
    }

    // Convenience sort by Comparator
    public static <T> void sort(ArrayList<T> list, Comparator<? super T> comp) {
        if (list == null) return;
        list.sort(comp);
    }
}
