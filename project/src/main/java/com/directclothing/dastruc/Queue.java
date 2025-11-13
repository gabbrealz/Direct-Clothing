package com.directclothing.dastruc;

import java.lang.reflect.Array;


public class Queue<T> {
    private T[] arr;
    private final Class<T> dataType;
    private int front = 0;  // index of the front of the queue
    private int rear = -1;  // index of the last element in the queue (set to -1 because rear is incremented per insert)
    private int elements = 0;


    @SuppressWarnings("unchecked")
    public Queue(Class<T> dataType) {
        this.dataType = dataType;
        arr = (T[]) Array.newInstance(dataType, 10);
    }
    
    @SuppressWarnings("unchecked")
    public Queue(Class<T> dataType, int capacity) {
        this.dataType = dataType;
        arr = (T[]) Array.newInstance(dataType, capacity);
    }


    public void add(T val) {
        rear++;
        
        if (elements == arr.length)
            grow();

        if (rear == arr.length)
            rear = 0;

        arr[rear] = val;
        elements++;
    }
    
    public T poll() {
        T returnVal = arr[front];
        arr[front++] = null;

        if (front == arr.length) front = 0;

        elements--;
        return returnVal;
    }

    public T peek() {return arr[front];}

    public boolean isEmpty() {return elements == 0;}

    public int size() {return elements;}

    public int capacity() {return arr.length;}

    @SuppressWarnings("unchecked")
    public void clear() {
        arr = (T[]) Array.newInstance(dataType, 10);        
        front = 0;
        rear = -1;
        elements = 0;
    }

    public void grow(int newCapacity) {
        if (newCapacity < elements)
            throw new IllegalArgumentException("New capacity for Queue cannot be less than current number of elements");

        else {

            @SuppressWarnings("unchecked")
            T[] newArr = (T[]) Array.newInstance(dataType, newCapacity);

            int counter = 0;

            for (int index=front; index < arr.length; index++) {
                if (arr[index] == null) {
                    rear = index;
                    break;
                }

                newArr[counter++] = arr[index];
            }

            if (front != 0) {            
                for (int index=0; index < front; index++) {
                    if (arr[index] == null) break;
                    newArr[counter++] = arr[index];
                }
                rear = counter;
            }

            front = 0;
            arr = newArr;
        }
    }

    public void grow() {
        grow(arr.length*2);
    }


    public T[] toArray() {return arr;}
}