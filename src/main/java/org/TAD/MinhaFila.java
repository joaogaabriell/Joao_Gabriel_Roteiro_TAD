package org.TAD;

import java.util.Arrays;
import java.util.NoSuchElementException;
public class MinhaFila {
    private int[] array;
    private int front;
    private int rear;
    private int size;

    public MinhaFila(int capacity) {
        array = new int[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    public void enqueue(int element) {
        if (size == array.length) {
            int[] novoArray = new int[Math.max(1, array.length * 2)];
            for (int i = 0; i < size; i++) {
                novoArray[i] = array[(front + i) % array.length];
            }
            array = novoArray;
            front = 0;
            rear = size - 1;
        }
        rear = (rear + 1) % array.length;
        array[rear] = element;
        size++;
    }

    public int dequeue() {
        if (size == 0) {
            throw new NoSuchElementException("Fila vazia");
        }
        int element = array[front];
        front = (front + 1) % array.length;
        size--;
        return element;
    }

    public int size() {
        return size;
    }
}
