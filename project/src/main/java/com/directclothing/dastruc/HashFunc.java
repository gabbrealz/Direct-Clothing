package com.directclothing.dastruc;


public interface HashFunc<K, V> {
    default int hashKey(K key) {
        return key.hashCode();
    }
    default int hashVal(V val) {
        return val.hashCode();
    }
}