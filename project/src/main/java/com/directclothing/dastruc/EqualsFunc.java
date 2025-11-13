package com.directclothing.dastruc;


public interface EqualsFunc<K, V> {

    default boolean compareKV(K key, V val) {
        return key.hashCode() == val.hashCode();
    }

    default boolean compareVV(V val1, V val2) {
        return val1.equals(val2);
    }
    
}