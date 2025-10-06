package call_center;

import java.util.LinkedList;
import java.util.NoSuchElementException;

public class Cola<T> {
private LinkedList<T> elementos;
    public Cola() {
        this.elementos = new LinkedList<>();
    }
    public void enqueue(T dato) {
        elementos.addLast(dato);
    }
    public T dequeue() {
        if (empty()) {
            throw new NoSuchElementException("La cola esta vacia, no se puede desencolar.");
        }
        return elementos.removeFirst();
    }
    public T dequeueUltimo() {
        if (empty()) {
            throw new NoSuchElementException("La cola esta vacia, no se puede desencolar.");
        }
        return elementos.removeLast();
    }
    public T peek() {
        if (empty()) {
            throw new NoSuchElementException("La cola esta vacia, no hay elementos para consultar.");
        }
         return elementos.getFirst();
    }
    public boolean empty() {
        return elementos.isEmpty();
    }
    public int size() {
        return elementos.size();
    }
    public void enqueuePrioritario(T dato) {
        elementos.addFirst(dato);
    }
    public LinkedList<T> getElementos() {
        return elementos;
    }
}