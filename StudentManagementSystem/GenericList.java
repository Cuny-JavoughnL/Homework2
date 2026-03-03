package Codes.Labs.StudentManagementSystem;

import java.util.ArrayList;
import java.util.Collections;

public class GenericList<T> {
    private ArrayList<T> items = new ArrayList<>();

    public void add(T item) { items.add(item); }
    public T get(int index) { return items.get(index); }
    public boolean remove(T item) { return items.remove(item); }
    public int size() { return items.size(); }
    public boolean isEmpty() { return items.isEmpty(); }
    public void clear() { items.clear(); }
    public boolean contains(T item) { return items.contains(item); }
    public ArrayList<T> getAll() { return new ArrayList<>(items); }
    public void addAll(ArrayList<T> other) { if (other != null) items.addAll(other); }

    public <U extends T> void addAllFrom(GenericList<U> other) {
        if (other == null) return;
        items.addAll(other.getAll());
    }

    @SuppressWarnings("unchecked")
    public void sort() {
        Collections.sort((ArrayList) items);
    }

    @SuppressWarnings("unchecked")
    public T findMax() {
        if (items.isEmpty()) return null;
        T max = items.get(0);
        if (!(max instanceof Comparable)) throw new IllegalStateException("T must be Comparable to find max");
        for (T t : items) {
            Comparable compT = (Comparable) t;
            if (compT.compareTo(max) > 0) max = t;
        }
        return max;
    }
}
