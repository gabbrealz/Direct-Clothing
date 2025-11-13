package com.directclothing.dastruc;

import java.lang.reflect.Array;


/*
 *  Similar to HashMap, but the key/hashcode can be derived from the values,
 *  so only an array of Values is needed
 * 
 *  The hash function must get the hashcode of the value, not the key.
 *  An additional generic type parameter K is used so the hashcode of V
 *  can also be calculated by using a different data type
 * 
 * 
 *  This implementation uses Open Addressing to resolve hash collisions
 *  A doule hash probing scheme is used to prevent clustering.
 * 
 *  Parallel arrays (elementArr and deletedArr) are used to satisfy the conditions of open addressing.
 *  elementArr contains the value itself, while deletedArr contains information on whether a
 *  specific index has ever been deleted.
 * 
 */

public class HashCollection<K, V> {
    private static final int DEFAULT_CAPACITY = 17;
    private static final float LOAD_FACTOR = 0.75f;

    private V[] elementArr;
    private boolean[] deletedArr;   // true = element was removed, false = element has not been removed

    private Class<V> dataType;
    private int elements = 0;

    private HashFunc<K, V> hashFunc = new HashFunc<K, V>() {};
    private EqualsFunc<K, V> equalsFunc = new EqualsFunc<K, V>() {};

    
    @SuppressWarnings("unchecked")
    public HashCollection(Class<V> dataType) {
        this.dataType = dataType;
        this.elementArr = (V[]) Array.newInstance(dataType, DEFAULT_CAPACITY);
        this.deletedArr = new boolean[DEFAULT_CAPACITY];
    }

    @SuppressWarnings("unchecked")
    public HashCollection(Class<V> dataType, HashFunc<K, V> hashFunc) {
        this.dataType = dataType;
        this.hashFunc = hashFunc;
        this.elementArr = (V[]) Array.newInstance(dataType, DEFAULT_CAPACITY);
        this.deletedArr = new boolean[DEFAULT_CAPACITY];
    }

    @SuppressWarnings("unchecked")
    public HashCollection(Class<V> dataType, int capacity) {
        this.dataType = dataType;
        this.elementArr = (V[]) Array.newInstance(dataType, capacity);
        this.deletedArr = new boolean[capacity];
    }

    @SuppressWarnings("unchecked")
    public HashCollection(Class<V> dataType, int capacity, HashFunc<K, V> hashFunc) {
        this.dataType = dataType;
        this.hashFunc = hashFunc;
        this.elementArr = (V[]) Array.newInstance(dataType, capacity);
        this.deletedArr = new boolean[capacity];
    }

    @SuppressWarnings("unchecked")
    public HashCollection(Class<V> dataType, EqualsFunc<K, V> equalsFunc) {
        this.dataType = dataType;
        this.equalsFunc = equalsFunc;
        this.elementArr = (V[]) Array.newInstance(dataType, DEFAULT_CAPACITY);
        this.deletedArr = new boolean[DEFAULT_CAPACITY];
    }

    @SuppressWarnings("unchecked")
    public HashCollection(Class<V> dataType, HashFunc<K, V> hashFunc, EqualsFunc<K, V> equalsFunc) {
        this.dataType = dataType;
        this.hashFunc = hashFunc;
        this.equalsFunc = equalsFunc;
        this.elementArr = (V[]) Array.newInstance(dataType, DEFAULT_CAPACITY);
        this.deletedArr = new boolean[DEFAULT_CAPACITY];
    }

    @SuppressWarnings("unchecked")
    public HashCollection(Class<V> dataType, int capacity, HashFunc<K, V> hashFunc, EqualsFunc<K, V> equalsFunc) {
        this.dataType = dataType;
        this.hashFunc = hashFunc;
        this.equalsFunc = equalsFunc;
        
        this.elementArr = (V[]) Array.newInstance(dataType, capacity);
        this.deletedArr = new boolean[capacity];
    }


    public void put(V val) {
        if (val == null) return;

        if ((float) elements++ / elementArr.length >= LOAD_FACTOR) 
            grow();

        int offset = 1;
        int hashIndex;
        
        V element;

        do {
            hashIndex = hashIndexByVal(val, offset++);
            element = elementArr[hashIndex];
            
            if (element != null && equalsFunc.compareVV(val, element))
                throw new IllegalArgumentException("Value already exists in HashCollection");

            // if (element != null) System.out.println("[PUT] " + val.toString() + " COLLISION WITH -> " + element.toString());
                
        } while (element != null);

        // System.out.println("[PUT] PROBES FOR VAL: " + val.toString() + " -> " + Integer.toString(offset-1));
            
        elementArr[hashIndex] = val;
    }


    public V get(K key) {
        int offset = 1;
        int hashIndex;
        V element;

        do {
            hashIndex = hashIndexByKey(key, offset++);
            element = elementArr[hashIndex];

            if (stopProbing(hashIndex)) return null;

            // if (element != null && !equalsFunc.compareKV(key, element)) System.out.println("[GET] " + key.toString() + " COLLISION WITH -> " + element.toString());
            
        } while (element == null || !equalsFunc.compareKV(key, element));

        // System.out.println("[GET] PROBES FOR KEY: " + key.toString() + " -> " + Integer.toString(offset-1));

        return element;
    }


    public V remove(K key) {
        int offset = 1;
        int hashIndex;
        V element;

        do {
            hashIndex = hashIndexByKey(key, offset++);
            element = elementArr[hashIndex];
            if (stopProbing(hashIndex)) return null;

            // if (element != null && !equalsFunc.compareKV(key, element)) System.out.println("[REM] " + key.toString() + " COLLISION WITH -> " + element.toString());
            
        } while (element == null || !equalsFunc.compareKV(key, element));

        // System.out.println("[REM] PROBES FOR KEY: " + key.toString() + " -> " + Integer.toString(offset-1));

        V value = element;

        elementArr[hashIndex] = null;
        deletedArr[hashIndex] = true;

        elements--;
        return value;
    }


    public boolean containsKey(K key) {
        int offset = 1;
        int hashIndex;
        V element;

        do {
            hashIndex = hashIndexByKey(key, offset++);
            element = elementArr[hashIndex];
            if (stopProbing(hashIndex)) return false;

        } while (element == null || !equalsFunc.compareKV(key, element));

        return true;
    }


    public int hashIndexByVal(V val, int offset) {
        int hash = Math.abs(hashFunc.hashVal(val));
        return (hash % elementArr.length + offset * (11 - hash % 11)) % elementArr.length;
    }

    public int hashIndexByKey(K key, int offset) {
        int hash = Math.abs(hashFunc.hashKey(key));
        return (hash % elementArr.length + offset * (11 - hash % 11)) % elementArr.length;
    }
    
    public void setHashFunc(HashFunc<K, V> newFunc) {
        this.hashFunc = newFunc;
        grow(elementArr.length);
    }

    public void setEqualsFunc(EqualsFunc<K, V> newFunc) {
        this.equalsFunc = newFunc;
        grow(elementArr.length);
    }
    
    public int size() {return elements;}
    
    public int capacity() {return elementArr.length;}

    public boolean isEmpty() {return elements == 0;}

    @SuppressWarnings("unchecked")
    public void clear() {
        elementArr = (V[]) Array.newInstance(dataType, DEFAULT_CAPACITY);
        deletedArr = new boolean[DEFAULT_CAPACITY];
    }


    @SuppressWarnings("unchecked")
    public void grow(int newSize) {
        if (newSize < elements)
            throw new IllegalArgumentException("Hash Collection capacity is less than current number of elements.");


        V[] oldElementArr = elementArr; 
        elementArr = (V[]) Array.newInstance(dataType, newSize);
        deletedArr = new boolean[newSize];

        int offset = 1;
        int hashIndex = 0;

        for (V element : oldElementArr) {
            if (element != null) {
                do {
                    hashIndex = hashIndexByVal(element, offset++);

                } while (elementArr[hashIndex] != null);
        
                elementArr[hashIndex] = element;
                offset = 1;
            }
        }
    }

    public void grow() {
        grow(elementArr.length*2);
    }


    public V[] values() {
        @SuppressWarnings("unchecked")
        V[] valueArr = (V[]) Array.newInstance(dataType, elements);
        int valueIndex = 0;

        for (V element : elementArr) {
            if (element == null) continue;
            valueArr[valueIndex++] = element;
        }

        return valueArr;
    }

    public V[] toArray() {
        return elementArr;
    }

    private boolean stopProbing(int index) {
        return elementArr[index] == null && !deletedArr[index];
    }
}    